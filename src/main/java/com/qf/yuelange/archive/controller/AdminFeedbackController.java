package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.config.OpenApiConfig;
import com.qf.yuelange.mybatis.entity.ArcFeedbackEntity;
import com.qf.yuelange.mybatis.mapper.ArcFeedbackMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 管理后台：意见反馈（小程序 feedback/submit） */
@Tag(name = "管理端-意见反馈", description = "管理后台反馈列表与删除")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/admin/feedback")
public class AdminFeedbackController {

    private static final int MAX_PAGE_SIZE = 100;

    @Resource
    private ArcFeedbackMapper arcFeedbackMapper;

    @Operation(summary = "反馈分页列表")
    @GetMapping("/list")
    public ApiResult<Map<String, Object>> list(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "pageSize", defaultValue = "10") int pageSize) {
        if (page < 1) {
            page = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        if (pageSize > MAX_PAGE_SIZE) {
            pageSize = MAX_PAGE_SIZE;
        }
        long total = arcFeedbackMapper.countAll();
        int offset = (page - 1) * pageSize;
        List<ArcFeedbackEntity> list = arcFeedbackMapper.selectPage(offset, pageSize);
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("list", list);
        data.put("total", total);
        data.put("page", page);
        data.put("pageSize", pageSize);
        return ApiResult.ok200(data);
    }

    @Operation(summary = "删除反馈")
    @DeleteMapping("/{id}")
    public ApiResult<Void> delete(@PathVariable("id") long id) {
        int n = arcFeedbackMapper.deleteById(id);
        if (n == 0) {
            return ApiResult.fail("记录不存在");
        }
        return ApiResult.ok200(null);
    }
}
