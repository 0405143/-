package com.qf.yuelange.archive.admin;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/** 管理后台仪表盘图表数据。 */
public class AdminStatsCharts implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 已支付单本订单：按图书饼图（Top8 + 其他） */
    private List<AdminStatItem> bookPaidByBook = new ArrayList<>();
    /** 已支付 VIP 订单：按套餐饼图（Top8 + 其他） */
    private List<AdminStatItem> vipPaidByPackage = new ArrayList<>();
    /** 近 7 日每日新注册用户 */
    private List<AdminStatItem> userNewLast7Days = new ArrayList<>();
    /** 各分类下图书数量 */
    private List<AdminStatItem> categoryBookCounts = new ArrayList<>();

    public List<AdminStatItem> getBookPaidByBook() {
        return bookPaidByBook;
    }

    public void setBookPaidByBook(List<AdminStatItem> bookPaidByBook) {
        this.bookPaidByBook = bookPaidByBook;
    }

    public List<AdminStatItem> getVipPaidByPackage() {
        return vipPaidByPackage;
    }

    public void setVipPaidByPackage(List<AdminStatItem> vipPaidByPackage) {
        this.vipPaidByPackage = vipPaidByPackage;
    }

    public List<AdminStatItem> getUserNewLast7Days() {
        return userNewLast7Days;
    }

    public void setUserNewLast7Days(List<AdminStatItem> userNewLast7Days) {
        this.userNewLast7Days = userNewLast7Days;
    }

    public List<AdminStatItem> getCategoryBookCounts() {
        return categoryBookCounts;
    }

    public void setCategoryBookCounts(List<AdminStatItem> categoryBookCounts) {
        this.categoryBookCounts = categoryBookCounts;
    }
}
