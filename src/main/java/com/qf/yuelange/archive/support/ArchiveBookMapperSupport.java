package com.qf.yuelange.archive.support;

import com.qf.yuelange.archive.domain.BookDef;
import com.qf.yuelange.archive.domain.BookPageDef;
import com.qf.yuelange.mybatis.entity.ArcBookEntity;
import com.qf.yuelange.mybatis.entity.ArcBookPageEntity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ArchiveBookMapperSupport {

    private ArchiveBookMapperSupport() {
    }

    public static String priceToString(BigDecimal price) {
        if (price == null) {
            return "0";
        }
        return price.stripTrailingZeros().toPlainString();
    }

    public static BookDef toBookDef(ArcBookEntity e, List<ArcBookPageEntity> pages) {
        if (e == null) {
            return null;
        }
        BookDef b = new BookDef();
        b.setId(e.getId());
        b.setCategoryId(e.getCategoryId());
        b.setTitle(e.getTitle());
        b.setDisplayTitle(e.getDisplayTitle());
        b.setIntro(e.getIntro());
        b.setDisplayIntro(e.getDisplayIntro());
        b.setCover(e.getCover());
        b.setPrice(priceToString(e.getPrice()));
        b.setReadCount(e.getReadCount() == null ? 0 : e.getReadCount());
        b.setAuthor(e.getAuthor());
        b.setTotalPages(e.getTotalPages() == null ? 0 : e.getTotalPages());
        b.setMaxReadablePage(e.getMaxReadablePage() == null ? 0 : e.getMaxReadablePage());
        b.setCanReadFull(Boolean.TRUE.equals(e.getCanReadFull()));
        List<BookPageDef> plist = new ArrayList<>();
        if (pages != null) {
            for (ArcBookPageEntity p : pages) {
                plist.add(new BookPageDef(
                        p.getPageNo() == null ? 0 : p.getPageNo(),
                        p.getImage() == null ? "" : p.getImage(),
                        p.getAudio() == null ? "" : p.getAudio()
                ));
            }
        }
        b.setPages(plist);
        return b;
    }

    public static Map<String, Object> categoryToMap(com.qf.yuelange.mybatis.entity.ArcBookCategoryEntity c) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", c.getId());
        m.put("name", c.getName());
        m.put("image", c.getImage());
        m.put("banner", c.getBanner() == null ? "" : c.getBanner());
        m.put("pid", c.getPid() == null ? 0 : c.getPid());
        return m;
    }

    public static Map<String, Object> vipPackageToMap(com.qf.yuelange.mybatis.entity.ArcVipPackageEntity p) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", p.getId());
        m.put("name", p.getName());
        m.put("price", priceToString(p.getPrice()));
        if (p.getDays() != null && p.getDays() > 0) {
            m.put("days", p.getDays());
        }
        if (p.getMonths() != null && p.getMonths() > 0) {
            m.put("months", p.getMonths());
        }
        return m;
    }

    public static Map<String, Object> enterpriseToMap(com.qf.yuelange.mybatis.entity.ArcEnterpriseEntity e) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", e.getId());
        m.put("name", e.getName());
        m.put("desc", e.getDescription() == null ? "" : e.getDescription());
        return m;
    }
}
