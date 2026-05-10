package com.qf.yuelange.archive.service;

import com.qf.yuelange.archive.support.ArchiveBookMapperSupport;
import com.qf.yuelange.mybatis.entity.ArcBookEntity;
import com.qf.yuelange.mybatis.entity.ArcVipPackageEntity;
import com.qf.yuelange.mybatis.mapper.ArcBookMapper;
import com.qf.yuelange.mybatis.mapper.ArcOrderBookMapper;
import com.qf.yuelange.mybatis.mapper.ArcOrderVipMapper;
import com.qf.yuelange.mybatis.mapper.ArcVipPackageMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ArchiveVipShopService {

    @Resource
    private ArcVipPackageMapper arcVipPackageMapper;
    @Resource
    private ArcBookMapper arcBookMapper;
    @Resource
    private ArcOrderVipMapper arcOrderVipMapper;
    @Resource
    private ArcOrderBookMapper arcOrderBookMapper;
    @Resource
    private ArchiveProfileService profileService;

    public List<Map<String, Object>> packages() {
        return arcVipPackageMapper.selectAll().stream()
                .map(ArchiveBookMapperSupport::vipPackageToMap)
                .collect(Collectors.toList());
    }

    public Map<String, Object> createVipOrder(Long userId, int packageId) {
        ArcVipPackageEntity pkg = arcVipPackageMapper.selectById(packageId);
        if (pkg == null) {
            throw new IllegalArgumentException("套餐不存在");
        }
        int days = 0;
        if (pkg.getDays() != null && pkg.getDays() > 0) {
            days = pkg.getDays();
        } else if (pkg.getMonths() != null && pkg.getMonths() > 0) {
            days = pkg.getMonths() * 30;
        }
        if (days <= 0) {
            throw new IllegalArgumentException("套餐未配置有效天数");
        }
        String orderNo = "VIP" + System.currentTimeMillis();
        BigDecimal amount = pkg.getPrice() == null ? BigDecimal.ZERO : pkg.getPrice();
        arcOrderVipMapper.insert(orderNo, userId, packageId, days, amount, 1);
        profileService.extendVip(userId, days);
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("order_no", orderNo);
        res.put("package_id", packageId);
        res.put("days", days);
        res.put("mock_paid", true);
        return res;
    }

    /**
     * 已支付单本购书记录（与小程序「书籍订单」对齐；不含 VIP，VIP 不产生单本订单）
     */
    public List<Map<String, Object>> listBookOrders(long userId) {
        List<Map<String, Object>> rows = arcOrderBookMapper.selectPaidRowsByUserId(userId);
        List<Map<String, Object>> out = new ArrayList<>();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        for (Map<String, Object> r : rows) {
            Map<String, Object> m = new LinkedHashMap<>();
            Object bidObj = firstMapValue(r, "book_id", "bookId");
            Long idVal = null;
            if (bidObj instanceof Number) {
                idVal = ((Number) bidObj).longValue();
            } else if (bidObj != null) {
                try {
                    idVal = Long.parseLong(String.valueOf(bidObj).trim());
                } catch (NumberFormatException ignored) {
                    idVal = null;
                }
            }
            m.put("id", idVal);
            Object orderNoObj = firstMapValue(r, "order_no", "orderNo");
            m.put("orderNo", orderNoObj == null ? "" : String.valueOf(orderNoObj));
            m.put("payTime", formatPayTime(firstMapValue(r, "pay_time", "payTime"), dtf));
            Object dispObj = firstMapValue(r, "display_title", "displayTitle");
            Object titleObj = firstMapValue(r, "title");
            String display = dispObj == null ? "" : String.valueOf(dispObj).trim();
            String title = titleObj == null ? "" : String.valueOf(titleObj).trim();
            m.put("name", !display.isEmpty() ? display : title);
            Object auth = firstMapValue(r, "author", "AUTHOR");
            m.put("author", auth == null ? "" : String.valueOf(auth));
            Object cover = firstMapValue(r, "cover", "COVER", "cover_url", "coverUrl", "thumb", "image");
            String coverStr = cover == null ? "" : String.valueOf(cover).trim();
            m.put("image", coverStr);
            m.put("cover", coverStr);
            BigDecimal listPrice = toBigDecimal(firstMapValue(r, "list_price", "listPrice"));
            BigDecimal paid = toBigDecimal(firstMapValue(r, "amount", "amount"));
            m.put("price", "￥" + ArchiveBookMapperSupport.priceToString(listPrice));
            m.put("actualPrice", "￥" + ArchiveBookMapperSupport.priceToString(paid));
            m.put("orderTime", m.get("payTime"));
            m.put("payMethod", "微信");
            out.add(m);
        }
        return out;
    }

    private static BigDecimal toBigDecimal(Object v) {
        if (v instanceof BigDecimal) {
            return (BigDecimal) v;
        }
        if (v == null) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(String.valueOf(v).trim());
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    /** MyBatis Map 的 key 在不同环境下大小写不一致时兜底取值 */
    private static Object firstMapValue(java.util.Map<String, Object> row, String... keys) {
        if (row == null || keys == null) {
            return null;
        }
        for (String key : keys) {
            if (key != null && row.containsKey(key)) {
                Object v = row.get(key);
                if (v != null && !String.valueOf(v).trim().isEmpty()) {
                    return v;
                }
            }
        }
        for (java.util.Map.Entry<String, Object> e : row.entrySet()) {
            String k = e.getKey();
            if (k == null) {
                continue;
            }
            for (String want : keys) {
                if (want != null && k.equalsIgnoreCase(want)) {
                    Object v = e.getValue();
                    if (v != null && !String.valueOf(v).trim().isEmpty()) {
                        return v;
                    }
                }
            }
        }
        return null;
    }

    private static String formatPayTime(Object payTime, DateTimeFormatter dtf) {
        if (payTime == null) {
            return "";
        }
        try {
            if (payTime instanceof java.time.LocalDateTime) {
                return dtf.format((java.time.LocalDateTime) payTime);
            }
            if (payTime instanceof java.sql.Timestamp) {
                return dtf.format(((java.sql.Timestamp) payTime).toLocalDateTime());
            }
            if (payTime instanceof Date) {
                return dtf.format(((Date) payTime).toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime());
            }
        } catch (Exception ignored) {
            // fall through
        }
        return String.valueOf(payTime);
    }

    public Map<String, Object> createBookOrder(Long userId, Long bookId) {
        if (bookId == null || bookId <= 0) {
            throw new IllegalArgumentException("无效的书籍 id");
        }
        ArcBookEntity book = arcBookMapper.selectById(bookId);
        if (book == null) {
            throw new IllegalArgumentException("书籍不存在");
        }
        String orderNo = "BOOK" + System.currentTimeMillis();
        BigDecimal amount = book.getPrice() == null ? BigDecimal.ZERO : book.getPrice();
        arcOrderBookMapper.insert(orderNo, userId, bookId, amount, 1);
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("order_no", orderNo);
        res.put("book_id", bookId);
        res.put("mock_paid", true);
        return res;
    }
}
