package com.qf.yuelange.archive.service;

import com.qf.yuelange.archive.domain.BookDef;
import com.qf.yuelange.archive.domain.BookPageDef;
import com.qf.yuelange.archive.support.ArchiveBookMapperSupport;
import com.qf.yuelange.mybatis.entity.ArcBookEntity;
import com.qf.yuelange.mybatis.entity.ArcBookPageEntity;
import com.qf.yuelange.mybatis.entity.ArcReadingBannerEntity;
import com.qf.yuelange.mybatis.mapper.ArcBookCategoryMapper;
import com.qf.yuelange.mybatis.mapper.ArcBookMapper;
import com.qf.yuelange.mybatis.mapper.ArcBookPageMapper;
import com.qf.yuelange.mybatis.mapper.ArcOrderBookMapper;
import com.qf.yuelange.mybatis.mapper.ArcReadingBannerMapper;
import com.qf.yuelange.mybatis.mapper.ArcUserBookshelfMapper;
import com.qf.yuelange.mybatis.mapper.ArcUserFavoriteMapper;
import com.qf.yuelange.mybatis.mapper.ArcEnterpriseBookMapper;
import com.qf.yuelange.mybatis.mapper.ArcEnterpriseApplyMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ArchiveReadingService {

    @Resource
    private ArcBookMapper arcBookMapper;
    @Resource
    private ArcBookPageMapper arcBookPageMapper;
    @Resource
    private ArcBookCategoryMapper arcBookCategoryMapper;
    @Resource
    private ArcReadingBannerMapper arcReadingBannerMapper;
    @Resource
    private ArcOrderBookMapper arcOrderBookMapper;
    @Resource
    private ArcUserFavoriteMapper arcUserFavoriteMapper;
    @Resource
    private ArcUserBookshelfMapper arcUserBookshelfMapper;
    @Resource
    private ArcEnterpriseBookMapper arcEnterpriseBookMapper;
    @Resource
    private ArcEnterpriseApplyMapper arcEnterpriseApplyMapper;

    private BookDef loadBook(long bookId) {
        ArcBookEntity e = arcBookMapper.selectById(bookId);
        if (e == null) {
            return null;
        }
        List<ArcBookPageEntity> pages = arcBookPageMapper.selectByBookId(bookId);
        return ArchiveBookMapperSupport.toBookDef(e, pages);
    }

    public List<Map<String, Object>> banners() {
        List<Map<String, Object>> out = new ArrayList<>();
        for (ArcReadingBannerEntity b : arcReadingBannerMapper.selectAll()) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", b.getId());
            m.put("image", b.getImage());
            m.put("book_id", b.getBookId());
            out.add(m);
        }
        return out;
    }

    public List<Map<String, Object>> categories(Long pid) {
        List<com.qf.yuelange.mybatis.entity.ArcBookCategoryEntity> allCategories = arcBookCategoryMapper.selectAll();
        
        // Convert all categories to map format first
        List<Map<String, Object>> allCategoryMaps = allCategories.stream()
                .map(ArchiveBookMapperSupport::categoryToMap)
                .collect(Collectors.toList());
        
        // If pid is specified, return only categories with that pid
        if (pid != null && pid > 0) {
            return allCategoryMaps.stream()
                    .filter(c -> c.get("pid").equals(pid))
                    .collect(Collectors.toList());
        }
        
        // Otherwise, build and return tree structure
        return buildCategoryTree(allCategoryMaps);
    }
    
    private List<Map<String, Object>> buildCategoryTree(List<Map<String, Object>> categories) {
        Map<Long, Map<String, Object>> categoryMap = new java.util.HashMap<>();
        List<Map<String, Object>> rootCategories = new java.util.ArrayList<>();
        
        // First pass: create map of all categories and add children list
        for (Map<String, Object> category : categories) {
            Long id = ((Number) category.get("id")).longValue();
            category.put("children", new java.util.ArrayList<Map<String, Object>>());
            categoryMap.put(id, category);
        }
        
        // Second pass: build tree structure
        for (Map<String, Object> category : categories) {
            Long pid = ((Number) category.get("pid")).longValue();
            if (pid == 0) {
                // This is a root category
                rootCategories.add(category);
            } else {
                // This is a child category, add to parent's children
                Map<String, Object> parent = categoryMap.get(pid);
                if (parent != null) {
                    @SuppressWarnings("unchecked")
                    java.util.List<Map<String, Object>> children = (java.util.List<Map<String, Object>>) parent.get("children");
                    children.add(category);
                }
            }
        }
        
        return rootCategories;
    }

    public Map<String, Object> bookList(Long categoryId, int page, int limit, Long userId) {
        Long cat = (categoryId == null || categoryId == 0) ? null : categoryId;
        int total = arcBookMapper.countByCategory(cat);
        int offset = Math.max(0, (page - 1) * limit);
        List<ArcBookEntity> rows = arcBookMapper.selectPage(cat, offset, limit);
        List<Map<String, Object>> slice = new ArrayList<>();
        for (ArcBookEntity e : rows) {
            BookDef b = ArchiveBookMapperSupport.toBookDef(e, null);
            slice.add(toListItem(b, userId));
        }
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("list", slice);
        res.put("total", total);
        res.put("page", page);
        return res;
    }

    public Map<String, Object> bookDetail(Long bookId, Long userId) {
        BookDef b = loadBook(bookId);
        if (b == null) {
            return null;
        }
        return toDetail(b, userId);
    }

    public Map<String, Object> bookPages(Long bookId, Long userId) {
        BookDef b = loadBook(bookId);
        if (b == null) {
            return null;
        }
        int maxPage = effectiveMaxReadablePage(b, userId);
        List<BookPageDef> pages = pagesForReading(b);
        List<Map<String, Object>> list = new ArrayList<>();
        for (BookPageDef p : pages) {
            if (p.getPageNo() <= maxPage) {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("page_no", p.getPageNo());
                m.put("image", p.getImage());
                m.put("audio", p.getAudio() == null ? "" : p.getAudio());
                list.add(m);
            }
        }
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("list", list);
        res.put("max_page", maxPage);
        res.put("total", Math.max(1, b.getTotalPages()));
        return res;
    }

    /**
     * 后台新建书往往尚未写入 arc_book_page：按 total_pages 生成占位页（封面图），保证小程序可翻页；
     * 已有分页数据则沿用库表。
     */
    private List<BookPageDef> pagesForReading(BookDef b) {
        List<BookPageDef> orig = b.getPages();
        if (orig != null && !orig.isEmpty()) {
            return orig;
        }
        int tp = b.getTotalPages() <= 0 ? 1 : b.getTotalPages();
        String cover = b.getCover() == null ? "" : b.getCover();
        List<BookPageDef> out = new ArrayList<>();
        for (int i = 1; i <= tp; i++) {
            out.add(new BookPageDef(i, cover, ""));
        }
        return out;
    }

    public Map<String, Object> content(Long bookId, Long chapterId, Integer page, String lang, Long userId) {
        BookDef b = loadBook(bookId);
        if (b == null) {
            return null;
        }
        int maxPage = effectiveMaxReadablePage(b, userId);
        int p = page == null ? 1 : page;
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("book_id", bookId);
        res.put("page", p);
        res.put("max_page", maxPage);
        res.put("html", "<p>扩展接口 content 演示：第 " + p + " 页</p>");
        return res;
    }

    public Object chapters(Long bookId, String lang, Long userId) {
        List<Map<String, Object>> chapters = new ArrayList<>();
        BookDef b = loadBook(bookId);
        int total = b == null ? 0 : b.getTotalPages();
        Map<String, Object> one = new LinkedHashMap<>();
        one.put("id", 1);
        one.put("title", "全文");
        one.put("page_start", 1);
        one.put("page_end", total);
        chapters.add(one);
        Map<String, Object> wrap = new LinkedHashMap<>();
        wrap.put("chapters", chapters);
        int maxReadable = b == null ? 0 : effectiveMaxReadablePage(b, userId);
        wrap.put("max_page", maxReadable);
        wrap.put("max_readable_page", maxReadable);
        return wrap;
    }

    private boolean hasPaidBook(long userId, long bookId) {
        return arcOrderBookMapper.countPaid(userId, bookId) > 0;
    }
    
    private boolean hasEnterpriseAccess(long userId, long bookId) {
        // 先检查用户是否有企业申请通过记录
        Long enterpriseId = arcEnterpriseApplyMapper.selectApprovedEnterpriseId(userId);
        if (enterpriseId == null) {
            return false;
        }
        // 再检查企业是否绑定了该书籍
        return arcEnterpriseBookMapper.existsByEnterpriseIdAndBookId(enterpriseId, bookId);
    }

    /**
     * 标价大于 0 视为「有价书」：即使库中 can_read_full=1 误标，也不对未购用户开放全书（仍走试读/购书）。
     * 免费书（标价 0）保留 can_read_full 语义。
     */
    private static boolean isListedPaidBook(BookDef b) {
        if (b == null) {
            return false;
        }
        try {
            String p = b.getPrice();
            if (p == null || p.trim().isEmpty()) {
                return false;
            }
            BigDecimal bd = new BigDecimal(p.trim());
            return bd.compareTo(BigDecimal.ZERO) > 0;
        } catch (Exception ignored) {
            return false;
        }
    }

    /** 书库「全员可读」仅对免费书生效 */
    private static boolean catalogFreeReadAll(BookDef b) {
        return b.isCanReadFull() && !isListedPaidBook(b);
    }

    private int effectiveMaxReadablePage(BookDef b, Long userId) {
        if (catalogFreeReadAll(b)) {
            return Math.max(1, b.getTotalPages());
        }
        if (userId != null && (hasPaidBook(userId, b.getId()) || hasEnterpriseAccess(userId, b.getId()))) {
            return Math.max(1, b.getTotalPages());
        }
        int total = b.getTotalPages() <= 0 ? 1 : b.getTotalPages();
        int cap = Math.min(Math.max(0, b.getMaxReadablePage()), total);
        if (cap <= 0) {
            if (!isListedPaidBook(b)) {
                return total;
            }
            return Math.min(total, 5);
        }
        return cap;
    }

    private Map<String, Object> toListItem(BookDef b, Long userId) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", b.getId());
        m.put("category_id", b.getCategoryId());
        m.put("title", b.getTitle());
        m.put("display_title", b.getDisplayTitle());
        m.put("intro", b.getIntro());
        m.put("display_intro", b.getDisplayIntro());
        m.put("cover", b.getCover());
        m.put("price", b.getPrice());
        m.put("read_count", b.getReadCount());
        m.put("author", b.getAuthor());
        return m;
    }

    private Map<String, Object> toDetail(BookDef b, Long userId) {
        Map<String, Object> m = toListItem(b, userId);
        m.put("total_pages", b.getTotalPages());
        m.put("max_readable_page", effectiveMaxReadablePage(b, userId));
        /** 会员与单本购书分离：VIP 不自动解锁付费书；有价书仅已购或试读，免费书可走书库「全文」标记 */
        boolean accessFull = catalogFreeReadAll(b);
        if (!accessFull && userId != null) {
            accessFull = hasPaidBook(userId, b.getId()) || hasEnterpriseAccess(userId, b.getId());
        }
        m.put("can_read_full", accessFull);
        /** 是否单本付费购买（不含 VIP、不含书库「免费全书」标记），供前端区分「已购」与「会员可读」 */
        boolean purchasedSingle = userId != null && hasPaidBook(userId, b.getId());
        m.put("purchased_book", purchasedSingle ? 1 : 0);
        /** 是否企业员工可免费阅读 */
        boolean enterpriseAccess = userId != null && hasEnterpriseAccess(userId, b.getId());
        m.put("enterprise_access", enterpriseAccess ? 1 : 0);
        boolean fav = userId != null && arcUserFavoriteMapper.count(userId, b.getId()) > 0;
        boolean shelf = userId != null && arcUserBookshelfMapper.count(userId, b.getId()) > 0;
        m.put("is_favorite", fav ? 1 : 0);
        m.put("on_bookshelf", shelf ? 1 : 0);
        if (userId != null) {
            Integer lp = arcUserBookshelfMapper.selectLastPage(userId, b.getId());
            int last = lp == null || lp < 1 ? 1 : lp;
            int tp = b.getTotalPages() < 1 ? 1 : b.getTotalPages();
            m.put("last_page", Math.min(last, tp));
        }
        return m;
    }
}
