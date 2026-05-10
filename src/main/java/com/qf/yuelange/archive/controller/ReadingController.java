package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveReadingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@Tag(name = "阅读与书库", description = "reading/** 为公开接口；带 Token 时详情等可返回用户相关字段")
@RestController
@RequestMapping("/api/archive/reading")
public class ReadingController {

    @Resource
    private ArchiveReadingService readingService;

    @Operation(summary = "首页轮播")
    @GetMapping("/banners")
    public ApiResult<List<Map<String, Object>>> banners() {
        return ApiResult.ok(readingService.banners());
    }

    @Operation(summary = "分类树", description = "参数 pid 为 null 或 0 时返回完整分类树，指定 pid 时返回该分类的子分类")
    @GetMapping("/categories")
    public ApiResult<List<Map<String, Object>>> categories(
            @RequestParam(value = "pid", required = false) Long pid,
            @RequestParam(value = "lang", required = false) String lang) {
        return ApiResult.ok(readingService.categories(pid));
    }

    @Operation(summary = "书籍列表", description = "分页 category_id、page、limit")
    @GetMapping("/bookList")
    public ApiResult<Map<String, Object>> bookList(
            HttpServletRequest request,
            @RequestParam(value = "category_id", defaultValue = "0") Long categoryId,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit,
            @RequestParam(value = "lang", required = false) String lang) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(readingService.bookList(categoryId, page, limit, uid));
    }

    @Operation(summary = "书籍详情", description = "参数 id 为书籍主键")
    @GetMapping("/bookDetail")
    public ApiResult<Map<String, Object>> bookDetail(
            HttpServletRequest request,
            @RequestParam("id") Long id,
            @RequestParam(value = "lang", required = false) String lang) {
        Long uid = ArchiveRequest.userId(request);
        Map<String, Object> data = readingService.bookDetail(id, uid);
        if (data == null) {
            return ApiResult.fail("书籍不存在");
        }
        return ApiResult.ok(data);
    }

    @Operation(summary = "书籍分页预览", description = "参数 book_id")
    @GetMapping("/bookPages")
    public ApiResult<Map<String, Object>> bookPages(
            HttpServletRequest request,
            @RequestParam("book_id") Long bookId,
            @RequestParam(value = "lang", required = false) String lang) {
        Long uid = ArchiveRequest.userId(request);
        Map<String, Object> data = readingService.bookPages(bookId, uid);
        if (data == null) {
            return ApiResult.fail("书籍不存在");
        }
        return ApiResult.ok(data);
    }

    @Operation(summary = "章节正文", description = "book_id 必填；chapter_id、page 可选")
    @GetMapping("/content")
    public ApiResult<Map<String, Object>> content(
            HttpServletRequest request,
            @RequestParam("book_id") Long bookId,
            @RequestParam(value = "chapter_id", required = false) Long chapterId,
            @RequestParam(value = "page", required = false) Integer page,
            @RequestParam(value = "lang", required = false) String lang) {
        Long uid = ArchiveRequest.userId(request);
        Map<String, Object> data = readingService.content(bookId, chapterId, page, lang, uid);
        if (data == null) {
            return ApiResult.fail("书籍不存在");
        }
        return ApiResult.ok(data);
    }

    @Operation(summary = "章节目录", description = "参数 book_id")
    @GetMapping("/chapters")
    public ApiResult<Object> chapters(
            HttpServletRequest request,
            @RequestParam("book_id") Long bookId,
            @RequestParam(value = "lang", required = false) String lang) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(readingService.chapters(bookId, lang, uid));
    }
}
