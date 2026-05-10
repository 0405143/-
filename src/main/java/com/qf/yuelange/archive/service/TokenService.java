package com.qf.yuelange.archive.service;

import com.qf.yuelange.archive.domain.ArchiveUser;
import com.qf.yuelange.mybatis.entity.ArcUserEntity;
import com.qf.yuelange.mybatis.mapper.ArcUserMapper;
import com.qf.yuelange.mybatis.mapper.ArcUserTokenMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 登录态与用户资料：MySQL arc_user_token + arc_user；内存仅作用户资料短期缓存。
 */
@Service
public class TokenService {

    private static final Logger log = LoggerFactory.getLogger(TokenService.class);

    public static final String REQUEST_USER_ID = "ARCHIVE_USER_ID";
    public static final String REQUEST_TOKEN = "ARCHIVE_TOKEN";

    @Resource
    private ArcUserMapper arcUserMapper;
    @Resource
    private ArcUserTokenMapper arcUserTokenMapper;

    /**
     * 0 表示 token 不过期；大于 0 时为秒数，签发与滑动续期均按该值。
     */
    @Value("${archive.auth.token-ttl-seconds:0}")
    private long tokenTtlSeconds;

    private final ConcurrentHashMap<Long, ArchiveUser> userCache = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        log.info("TokenService：arc_user / arc_user_token；token-ttl-seconds={}", tokenTtlSeconds);
    }

    /**
     * 与数据库存的一致 token：去首尾空白、URL 解码一次、去掉误放在头里的 "Bearer " 前缀。
     */
    public static String normalizeToken(String raw) {
        if (raw == null) {
            return null;
        }
        String t = raw.trim();
        if (t.isEmpty()) {
            return null;
        }
        try {
            t = URLDecoder.decode(t, StandardCharsets.UTF_8.name()).trim();
        } catch (Exception ignored) {
            // 保持原样
        }
        if (t.regionMatches(true, 0, "Bearer ", 0, 7)) {
            t = t.substring(7).trim();
        }
        // 重复同名头被合并为 "uuid1, uuid2" 时只取第一段（与库中 32 位 token 对齐）
        int comma = t.indexOf(',');
        if (comma >= 0) {
            t = t.substring(0, comma).trim();
        }
        return t.isEmpty() ? null : t;
    }

    public static ArchiveUser fromEntity(ArcUserEntity e) {
        if (e == null) {
            return null;
        }
        ArchiveUser u = new ArchiveUser(e.getId());
        u.setNickname(e.getNickname() == null ? "" : e.getNickname());
        u.setAvatar(e.getAvatar() == null ? "" : e.getAvatar());
        u.setOpenid(e.getOpenid() == null ? "" : e.getOpenid());
        long vip = e.getVipExpireTime() == null ? 0L : e.getVipExpireTime();
        u.setVipExpireTime(vip);
        return u;
    }

    public Long getUserId(String token) {
        String t = normalizeToken(token);
        if (t == null) {
            return null;
        }
        return arcUserTokenMapper.selectUserIdByToken(t);
    }

    public void slideTokenExpiry(String token) {
        if (tokenTtlSeconds <= 0) {
            return;
        }
        String t = normalizeToken(token);
        if (t == null) {
            return;
        }
        long exp = Instant.now().getEpochSecond() + tokenTtlSeconds;
        arcUserTokenMapper.updateExpireTime(t, exp);
    }

    public String issueToken(long userId) {
        String tok = UUID.randomUUID().toString().replace("-", "");
        long exp = 0L;
        if (tokenTtlSeconds > 0) {
            exp = Instant.now().getEpochSecond() + tokenTtlSeconds;
        }
        arcUserTokenMapper.insert(tok, userId, exp);
        userCache.remove(userId);
        return tok;
    }

    public ArchiveUser getUser(Long userId) {
        if (userId == null) {
            return null;
        }
        ArchiveUser cached = userCache.get(userId);
        if (cached != null) {
            return cached;
        }
        ArcUserEntity row = arcUserMapper.selectById(userId);
        if (row == null) {
            return null;
        }
        ArchiveUser u = fromEntity(row);
        userCache.put(userId, u);
        return u;
    }

    public void touchUser(Long userId) {
        getUser(userId);
    }

    public ArchiveUser ensureUser(Long userId) {
        ArchiveUser u = getUser(userId);
        if (u == null) {
            throw new IllegalStateException("用户不存在: " + userId);
        }
        return u;
    }

    public void saveUser(ArchiveUser user) {
        if (user == null || user.getId() == null) {
            return;
        }
        ArcUserEntity row = new ArcUserEntity();
        row.setId(user.getId());
        row.setNickname(user.getNickname());
        row.setAvatar(user.getAvatar());
        row.setOpenid(user.getOpenid() == null || user.getOpenid().isEmpty() ? null : user.getOpenid());
        row.setVipExpireTime(user.getVipExpireTime());
        row.setLang("zh");
        arcUserMapper.updateById(row);
        userCache.put(user.getId(), user);
    }
}
