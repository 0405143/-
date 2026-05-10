package com.qf.yuelange.archive.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ArchiveUser {

    private Long id;
    private String nickname;
    private String avatar;
    /** 微信 openid（真实登录后由服务端写入） */
    private String openid = "";
    /**
     * VIP 到期时间（秒级 Unix 时间戳，与文档一致）
     */
    private long vipExpireTime;

    /** 已购电子书 id（单本付费解锁全文，与 VIP 并列） */
    private final Set<Long> purchasedBookIds =
            Collections.synchronizedSet(new LinkedHashSet<>());

    public ArchiveUser() {
    }

    public ArchiveUser(Long id) {
        this.id = id;
        this.nickname = "读者" + id;
        this.avatar = "";
        this.vipExpireTime = 0L;
    }

    public static ArchiveUser newGuest(Long id) {
        return new ArchiveUser(id);
    }

    public Map<String, Object> toUserinfoMap() {
        Map<String, Object> m = new HashMap<>();
        m.put("id", id);
        m.put("nickname", nickname);
        m.put("avatar", avatar);
        m.put("openid", openid == null ? "" : openid);
        m.put("vip_expiretime", vipExpireTime);
        return m;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getOpenid() {
        return openid;
    }

    public void setOpenid(String openid) {
        this.openid = openid == null ? "" : openid;
    }

    public long getVipExpireTime() {
        return vipExpireTime;
    }

    public void setVipExpireTime(long vipExpireTime) {
        this.vipExpireTime = vipExpireTime;
    }

    public boolean vipActive() {
        long now = System.currentTimeMillis() / 1000;
        return vipExpireTime > now;
    }

    public void addPurchasedBook(Long bookId) {
        if (bookId != null && bookId > 0) {
            purchasedBookIds.add(bookId);
        }
    }

    public boolean ownsBook(long bookId) {
        return purchasedBookIds.contains(bookId);
    }

    public List<Long> copyPurchasedBookIds() {
        synchronized (purchasedBookIds) {
            return new ArrayList<>(purchasedBookIds);
        }
    }

    public void replacePurchasedBookIds(List<Long> ids) {
        synchronized (purchasedBookIds) {
            purchasedBookIds.clear();
            if (ids != null) {
                for (Long id : ids) {
                    addPurchasedBook(id);
                }
            }
        }
    }
}
