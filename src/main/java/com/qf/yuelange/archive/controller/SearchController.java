package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveSearchService;
import com.qf.yuelange.config.OpenApiConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@Tag(name = "搜索", description = "search/index 公开；历史与清空需登录")
@RestController
@RequestMapping("/api/archive/search")
public class SearchController {

    @Resource
    private ArchiveSearchService searchService;

    @Operation(summary = "搜索", description = "公开；keyword、page、limit、lang")
    @GetMapping("/index")
    public ApiResult<Map<String, Object>> index(
            HttpServletRequest request,
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit,
            @RequestParam(value = "lang", required = false) String lang) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(searchService.search(keyword, page, limit, uid));
    }

    @Operation(summary = "搜索历史")
    @SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
    @GetMapping("/history")
    public ApiResult<List<String>> history(HttpServletRequest request) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(searchService.history(uid));
    }

    @Operation(summary = "清空搜索历史")
    @SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
    @PostMapping("/clearHistory")
    public ApiResult<Void> clearHistory(HttpServletRequest request) {
        Long uid = ArchiveRequest.userId(request);
        searchService.clearHistory(uid);
        return ApiResult.ok(null);
    }
}
