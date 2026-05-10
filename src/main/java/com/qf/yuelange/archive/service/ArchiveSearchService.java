package com.qf.yuelange.archive.service;

import com.qf.yuelange.archive.domain.BookDef;
import com.qf.yuelange.archive.support.ArchiveBookMapperSupport;
import com.qf.yuelange.mybatis.entity.ArcBookEntity;
import com.qf.yuelange.mybatis.mapper.ArcBookMapper;
import com.qf.yuelange.mybatis.mapper.ArcUserSearchHistoryMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ArchiveSearchService {

    @Resource
    private ArcBookMapper arcBookMapper;
    @Resource
    private ArcUserSearchHistoryMapper arcUserSearchHistoryMapper;

    public Map<String, Object> search(String keyword, int page, int limit, Long userId) {
        if (userId != null && keyword != null && !keyword.trim().isEmpty()) {
            arcUserSearchHistoryMapper.insert(userId, keyword.trim());
        }
        List<ArcBookEntity> all;
        if (keyword == null || keyword.trim().isEmpty()) {
            all = arcBookMapper.selectPage(null, 0, 10_000);
        } else {
            String kw = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";
            all = arcBookMapper.search(kw);
        }
        int from = Math.max(0, (page - 1) * limit);
        int to = Math.min(all.size(), from + limit);
        List<Map<String, Object>> items;
        if (from >= all.size()) {
            items = new ArrayList<>();
        } else {
            items = all.subList(from, to).stream()
                    .map(e -> toBookRow(ArchiveBookMapperSupport.toBookDef(e, null)))
                    .collect(Collectors.toList());
        }
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("list", items);
        res.put("total", all.size());
        res.put("page", page);
        return res;
    }

    private Map<String, Object> toBookRow(BookDef b) {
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

    public List<String> history(Long userId) {
        List<String> raw = arcUserSearchHistoryMapper.selectRecentKeywords(userId);
        LinkedHashSet<String> seen = new LinkedHashSet<>();
        for (String k : raw) {
            if (k != null && !k.trim().isEmpty()) {
                seen.add(k.trim());
            }
        }
        return new ArrayList<>(seen);
    }

    public void clearHistory(Long userId) {
        arcUserSearchHistoryMapper.deleteByUserId(userId);
    }
}
