package com.qf.yuelange.archive.service;

import com.qf.yuelange.mybatis.mapper.ArcUserBookshelfMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ArchiveBookshelfService {

    @Resource
    private ArcUserBookshelfMapper arcUserBookshelfMapper;

    /** MyBatis Map 的 key 在不同驱动下可能出现大小写差异，统一按不区分大小写取值 */
    private static Object mapGetIgnoreCase(Map<String, ?> row, String key) {
        if (row == null || key == null) {
            return null;
        }
        if (row.containsKey(key)) {
            return row.get(key);
        }
        for (Map.Entry<String, ?> e : row.entrySet()) {
            String k = e.getKey();
            if (k != null && k.equalsIgnoreCase(key)) {
                return e.getValue();
            }
        }
        return null;
    }

    public List<Map<String, Object>> index(Long userId) {
        List<Map<String, Object>> rows = arcUserBookshelfMapper.selectRowsByUserId(userId);
        List<Map<String, Object>> list = new ArrayList<>();
        for (Map<String, Object> r : rows) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("book_id", mapGetIgnoreCase(r, "book_id"));
            m.put("title", mapGetIgnoreCase(r, "title"));
            m.put("display_title", mapGetIgnoreCase(r, "display_title"));
            m.put("author", mapGetIgnoreCase(r, "author"));
            m.put("cover", mapGetIgnoreCase(r, "cover"));
            m.put("read_count", mapGetIgnoreCase(r, "read_count"));
            Object lp = mapGetIgnoreCase(r, "last_page");
            m.put("last_page", lp == null ? 1 : lp);
            list.add(m);
        }
        return list;
    }

    public void add(Long userId, Long bookId) {
        arcUserBookshelfMapper.upsert(userId, bookId, 1);
    }

    public void remove(Long userId, Long bookId) {
        arcUserBookshelfMapper.delete(userId, bookId);
    }

    public void progress(Long userId, Long bookId, int lastPage) {
        arcUserBookshelfMapper.upsert(userId, bookId, lastPage);
    }
}
