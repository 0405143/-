package com.qf.yuelange.archive.service;

import com.qf.yuelange.mybatis.mapper.ArcUserFavoriteMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ArchiveFavoriteService {

    @Resource
    private ArcUserFavoriteMapper arcUserFavoriteMapper;

    public List<Map<String, Object>> index(Long userId) {
        List<Map<String, Object>> rows = arcUserFavoriteMapper.selectRowsByUserId(userId);
        List<Map<String, Object>> list = new ArrayList<>();
        for (Map<String, Object> r : rows) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("book_id", r.get("book_id"));
            m.put("title", r.get("title"));
            m.put("cover", r.get("cover"));
            m.put("read_count", r.get("read_count"));
            list.add(m);
        }
        return list;
    }

    public Map<String, Object> status(Long userId, Long bookId) {
        boolean on = arcUserFavoriteMapper.count(userId, bookId) > 0;
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("favorited", on ? 1 : 0);
        return m;
    }

    public Map<String, Object> toggle(Long userId, Long bookId) {
        if (arcUserFavoriteMapper.count(userId, bookId) > 0) {
            arcUserFavoriteMapper.delete(userId, bookId);
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("favorited", 0);
            return m;
        }
        arcUserFavoriteMapper.insert(userId, bookId);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("favorited", 1);
        return m;
    }
}
