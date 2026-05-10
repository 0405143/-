package com.qf.yuelange.archive.service;

import com.qf.yuelange.mybatis.mapper.ArcCmsPageMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class ArchiveCmsService {

    @Resource
    private ArcCmsPageMapper arcCmsPageMapper;

    public Map<String, Object> page(String key, String lang) {
        com.qf.yuelange.mybatis.entity.ArcCmsPageEntity row =
                arcCmsPageMapper.selectByKey(key == null ? "" : key);
        String html = row == null || row.getContentHtml() == null ? "" : row.getContentHtml();
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("key", key);
        m.put("content", html);
        return m;
    }
}
