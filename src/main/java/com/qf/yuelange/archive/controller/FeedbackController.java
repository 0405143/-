package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveFeedbackService;
import com.qf.yuelange.config.OpenApiConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@Tag(name = "意见反馈", description = "提交反馈，需登录")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/archive/feedback")
public class FeedbackController {

    @Resource
    private ArchiveFeedbackService feedbackService;

    @Operation(summary = "提交反馈", description = "content 必填；images 可选（多图约定为字符串，与客户端一致）")
    @PostMapping("/submit")
    public ApiResult<Void> submit(
            HttpServletRequest request,
            @RequestParam("content") String content,
            @RequestParam(value = "images", required = false) String images) {
        Long uid = ArchiveRequest.userId(request);
        feedbackService.submit(uid, content, images);
        return ApiResult.ok(null);
    }
}
