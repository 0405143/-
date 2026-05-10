package com.qf.yuelange.archive.service;

import com.qf.yuelange.mybatis.mapper.ArcFeedbackMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ArchiveFeedbackService {

    private static final Logger log = LoggerFactory.getLogger(ArchiveFeedbackService.class);

    @Resource
    private ArcFeedbackMapper arcFeedbackMapper;

    public void submit(Long userId, String content, String images) {
        arcFeedbackMapper.insert(userId, content == null ? "" : content, images == null ? "" : images);
        log.info("feedback saved userId={}", userId);
    }
}
