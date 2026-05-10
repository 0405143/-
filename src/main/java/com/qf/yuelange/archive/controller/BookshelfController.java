package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveBookshelfService;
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

@Tag(name = "书架", description = "书架列表、加删、阅读进度，需登录")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/archive/bookshelf")
public class BookshelfController {

    @Resource
    private ArchiveBookshelfService bookshelfService;

    @Operation(summary = "书架列表")
    @GetMapping("/index")
    public ApiResult<List<Map<String, Object>>> index(
            HttpServletRequest request,
            @RequestParam(value = "lang", required = false) String lang) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(bookshelfService.index(uid));
    }

    @Operation(summary = "加入书架", description = "参数 book_id")
    @PostMapping("/add")
    public ApiResult<Void> add(HttpServletRequest request, @RequestParam("book_id") Long bookId) {
        Long uid = ArchiveRequest.userId(request);
        bookshelfService.add(uid, bookId);
        return ApiResult.ok(null);
    }

    @Operation(summary = "移出书架", description = "参数 book_id")
    @PostMapping("/remove")
    public ApiResult<Void> remove(HttpServletRequest request, @RequestParam("book_id") Long bookId) {
        Long uid = ArchiveRequest.userId(request);
        bookshelfService.remove(uid, bookId);
        return ApiResult.ok(null);
    }

    @Operation(summary = "更新阅读进度", description = "参数 book_id、last_page")
    @PostMapping("/progress")
    public ApiResult<Void> progress(
            HttpServletRequest request,
            @RequestParam("book_id") Long bookId,
            @RequestParam("last_page") int lastPage) {
        Long uid = ArchiveRequest.userId(request);
        bookshelfService.progress(uid, bookId, lastPage);
        return ApiResult.ok(null);
    }
}
