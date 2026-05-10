package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveFavoriteService;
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

@Tag(name = "收藏", description = "列表、状态、切换收藏，需登录")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/archive/favorite")
public class FavoriteController {

    @Resource
    private ArchiveFavoriteService favoriteService;

    @Operation(summary = "收藏列表")
    @GetMapping("/index")
    public ApiResult<List<Map<String, Object>>> index(
            HttpServletRequest request,
            @RequestParam(value = "lang", required = false) String lang) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(favoriteService.index(uid));
    }

    @Operation(summary = "是否收藏", description = "参数 book_id")
    @GetMapping("/status")
    public ApiResult<Map<String, Object>> status(
            HttpServletRequest request,
            @RequestParam("book_id") Long bookId,
            @RequestParam(value = "lang", required = false) String lang) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(favoriteService.status(uid, bookId));
    }

    @Operation(summary = "切换收藏", description = "参数 book_id")
    @PostMapping("/toggle")
    public ApiResult<Map<String, Object>> toggle(
            HttpServletRequest request,
            @RequestParam("book_id") Long bookId) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(favoriteService.toggle(uid, bookId));
    }
}
