package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveCmsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@Tag(name = "CMS 页面", description = "按 key 取单页内容，公开")
@RestController
@RequestMapping("/api/archive/cms")
public class CmsController {

    @Resource
    private ArchiveCmsService cmsService;

    @Operation(summary = "CMS 单页", description = "参数 key 必填，lang 可选")
    @GetMapping("/page")
    public ApiResult<Map<String, Object>> page(
            @RequestParam("key") String key,
            @RequestParam(value = "lang", required = false) String lang) {
        return ApiResult.ok(cmsService.page(key, lang));
    }
}
