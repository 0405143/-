package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@Tag(name = "微信登录", description = "小程序 code / js_code 换 token，公开")
@RestController
@RequestMapping("/api/archive/wxauth")
public class WxAuthController {

    @Resource
    private ArchiveAuthService archiveAuthService;

    /** gdy2：postJson，Content-Type application/json，body 含 code（或 js_code） */
    @Operation(summary = "微信登录(JSON)", description = "Content-Type: application/json，body 字段 code 或 js_code")
    @PostMapping(value = "/wxlogin", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ApiResult<Map<String, Object>> wxLoginJson(@RequestBody(required = false) Map<String, Object> body)
            throws Exception {
        String code = resolveCodeFromBody(body);
        if (code == null || code.trim().isEmpty()) {
            return ApiResult.fail("缺少登录凭证 code");
        }
        return ApiResult.ok(archiveAuthService.wxLogin(code));
    }

    /** 表单 POST：code 或 js_code */
    @Operation(summary = "微信登录(表单)", description = "Content-Type: application/x-www-form-urlencoded，参数 code 或 js_code")
    @PostMapping(value = "/wxlogin", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResult<Map<String, Object>> wxLoginForm(
            @RequestParam(value = "code", required = false) String code,
            @RequestParam(value = "js_code", required = false) String jsCode) throws Exception {
        String c = code != null && !code.isEmpty() ? code : jsCode;
        if (c == null || c.trim().isEmpty()) {
            return ApiResult.fail("缺少登录凭证 code");
        }
        return ApiResult.ok(archiveAuthService.wxLogin(c));
    }

    private static String resolveCodeFromBody(Map<String, Object> body) {
        if (body == null) {
            return null;
        }
        Object c = body.get("code");
        if (c == null) {
            c = body.get("js_code");
        }
        return c == null ? null : String.valueOf(c);
    }
}
