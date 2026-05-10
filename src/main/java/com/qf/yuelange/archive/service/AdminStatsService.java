package com.qf.yuelange.archive.service;

import com.qf.yuelange.archive.admin.AdminStatItem;
import com.qf.yuelange.archive.admin.AdminStatsCharts;
import com.qf.yuelange.mybatis.mapper.AdminStatsMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminStatsService {

    private static final DateTimeFormatter DAY_KEY = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter DAY_LABEL = DateTimeFormatter.ofPattern("MM/dd");

    @Resource
    private AdminStatsMapper adminStatsMapper;

    public AdminStatsCharts loadCharts() {
        AdminStatsCharts charts = new AdminStatsCharts();
        charts.setBookPaidByBook(buildPaidByBookPie());
        charts.setVipPaidByPackage(buildPaidByVipPackagePie());
        charts.setCategoryBookCounts(adminStatsMapper.selectCategoryBookBar());
        charts.setUserNewLast7Days(fillLast7Days(adminStatsMapper.selectUserRegistByDay()));
        return charts;
    }

    private List<AdminStatItem> fillLast7Days(List<AdminStatItem> raw) {
        Map<String, Long> byDay = new HashMap<>();
        if (raw != null) {
            for (AdminStatItem it : raw) {
                if (it.getName() != null) {
                    byDay.put(it.getName(), it.getValue());
                }
            }
        }
        List<AdminStatItem> out = new ArrayList<>(7);
        LocalDate today = LocalDate.now();
        for (int i = 6; i >= 0; i--) {
            LocalDate d = today.minusDays(i);
            String key = d.format(DAY_KEY);
            long v = byDay.getOrDefault(key, 0L);
            out.add(new AdminStatItem(d.format(DAY_LABEL), v));
        }
        return out;
    }

    /** 已付单本：按图书 Top8，其余合并为「其他」。 */
    private List<AdminStatItem> buildPaidByBookPie() {
        long total = adminStatsMapper.countBookOrderPaid();
        if (total <= 0) {
            return Collections.emptyList();
        }
        List<AdminStatItem> top = adminStatsMapper.selectBookPaidByBookTop();
        if (top == null || top.isEmpty()) {
            return Collections.emptyList();
        }
        List<AdminStatItem> out = new ArrayList<>();
        long sumTop = 0;
        for (AdminStatItem it : top) {
            out.add(new AdminStatItem(shorten(it.getName(), 32), it.getValue()));
            sumTop += it.getValue();
        }
        long other = total - sumTop;
        if (other > 0) {
            out.add(new AdminStatItem("其他", other));
        }
        return out;
    }

    /** 已付 VIP：按套餐 Top8，其余合并为「其他」。 */
    private List<AdminStatItem> buildPaidByVipPackagePie() {
        long total = adminStatsMapper.countVipOrderPaid();
        if (total <= 0) {
            return Collections.emptyList();
        }
        List<AdminStatItem> top = adminStatsMapper.selectVipPaidByPackageTop();
        if (top == null || top.isEmpty()) {
            return Collections.emptyList();
        }
        List<AdminStatItem> out = new ArrayList<>();
        long sumTop = 0;
        for (AdminStatItem it : top) {
            out.add(new AdminStatItem(shorten(it.getName(), 28), it.getValue()));
            sumTop += it.getValue();
        }
        long other = total - sumTop;
        if (other > 0) {
            out.add(new AdminStatItem("其他", other));
        }
        return out;
    }

    private static String shorten(String s, int maxChars) {
        if (s == null) {
            return "";
        }
        String t = s.trim();
        if (t.length() <= maxChars) {
            return t.isEmpty() ? "（未命名）" : t;
        }
        return t.substring(0, Math.max(1, maxChars - 1)) + "…";
    }
}
