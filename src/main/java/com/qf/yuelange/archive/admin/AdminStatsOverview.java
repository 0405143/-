package com.qf.yuelange.archive.admin;

import java.io.Serializable;

/**
 * 管理后台工作台聚合指标（单行查询映射）。
 */
public class AdminStatsOverview implements Serializable {

    private static final long serialVersionUID = 1L;

    private long bookTotal;
    private long bookOnline;
    private long userTotal;
    /** 近 7 天有资料更新的用户数（近似活跃） */
    private long userActive7d;
    private long userNewToday;
    private long categoryTotal;
    private long bannerTotal;
    private long bannerOnline;
    private long feedbackTotal;
    private long bookshelfRows;
    private long bookshelfUsers;
    private long favoriteRows;
    private long favoriteUsers;
    private long bookOrderPaid;
    private long vipOrderPaid;
    private long usersWithSession;

    public long getBookTotal() {
        return bookTotal;
    }

    public void setBookTotal(long bookTotal) {
        this.bookTotal = bookTotal;
    }

    public long getBookOnline() {
        return bookOnline;
    }

    public void setBookOnline(long bookOnline) {
        this.bookOnline = bookOnline;
    }

    public long getUserTotal() {
        return userTotal;
    }

    public void setUserTotal(long userTotal) {
        this.userTotal = userTotal;
    }

    public long getUserActive7d() {
        return userActive7d;
    }

    public void setUserActive7d(long userActive7d) {
        this.userActive7d = userActive7d;
    }

    public long getUserNewToday() {
        return userNewToday;
    }

    public void setUserNewToday(long userNewToday) {
        this.userNewToday = userNewToday;
    }

    public long getCategoryTotal() {
        return categoryTotal;
    }

    public void setCategoryTotal(long categoryTotal) {
        this.categoryTotal = categoryTotal;
    }

    public long getBannerTotal() {
        return bannerTotal;
    }

    public void setBannerTotal(long bannerTotal) {
        this.bannerTotal = bannerTotal;
    }

    public long getBannerOnline() {
        return bannerOnline;
    }

    public void setBannerOnline(long bannerOnline) {
        this.bannerOnline = bannerOnline;
    }

    public long getFeedbackTotal() {
        return feedbackTotal;
    }

    public void setFeedbackTotal(long feedbackTotal) {
        this.feedbackTotal = feedbackTotal;
    }

    public long getBookshelfRows() {
        return bookshelfRows;
    }

    public void setBookshelfRows(long bookshelfRows) {
        this.bookshelfRows = bookshelfRows;
    }

    public long getBookshelfUsers() {
        return bookshelfUsers;
    }

    public void setBookshelfUsers(long bookshelfUsers) {
        this.bookshelfUsers = bookshelfUsers;
    }

    public long getFavoriteRows() {
        return favoriteRows;
    }

    public void setFavoriteRows(long favoriteRows) {
        this.favoriteRows = favoriteRows;
    }

    public long getFavoriteUsers() {
        return favoriteUsers;
    }

    public void setFavoriteUsers(long favoriteUsers) {
        this.favoriteUsers = favoriteUsers;
    }

    public long getBookOrderPaid() {
        return bookOrderPaid;
    }

    public void setBookOrderPaid(long bookOrderPaid) {
        this.bookOrderPaid = bookOrderPaid;
    }

    public long getVipOrderPaid() {
        return vipOrderPaid;
    }

    public void setVipOrderPaid(long vipOrderPaid) {
        this.vipOrderPaid = vipOrderPaid;
    }

    public long getUsersWithSession() {
        return usersWithSession;
    }

    public void setUsersWithSession(long usersWithSession) {
        this.usersWithSession = usersWithSession;
    }
}
