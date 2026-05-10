package com.qf.yuelange.archive.service;

import com.qf.yuelange.archive.domain.ArchiveUser;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class ArchiveProfileService {

    @Resource
    private TokenService tokenService;

    public Map<String, Object> index(Long userId) {
        ArchiveUser u = tokenService.ensureUser(userId);
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("userinfo", u.toUserinfoMap());
        data.put("vip_active", u.vipActive() ? 1 : 0);
        data.put("vip_expire", u.getVipExpireTime());
        return data;
    }

    public void update(Long userId, String nickname, String avatar, String lang) {
        ArchiveUser u = tokenService.ensureUser(userId);
        if (nickname != null && !nickname.isEmpty()) {
            u.setNickname(nickname);
        }
        if (avatar != null && !avatar.isEmpty()) {
            u.setAvatar(avatar);
        }
        tokenService.saveUser(u);
    }

    public void extendVip(Long userId, int days) {
        ArchiveUser u = tokenService.ensureUser(userId);
        long now = System.currentTimeMillis() / 1000;
        long base = Math.max(u.getVipExpireTime(), now);
        u.setVipExpireTime(base + days * 86400L);
        tokenService.saveUser(u);
    }
}
