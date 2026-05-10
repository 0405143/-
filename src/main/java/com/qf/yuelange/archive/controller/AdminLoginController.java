package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

/**
 * 管理后台（admin-web）登录：JSON 与前端 axios 约定一致。
 */
@Tag(name = "管理端-登录", description = "admin-web 登录接口")
@RestController
public class AdminLoginController {

    @Resource
    private ArchiveAuthService archiveAuthService;

    @Schema(name = "AdminLoginRequest", description = "管理端登录请求体")
    public static class LoginRequest {
        @Schema(description = "登录账号", example = "admin")
        public String username;
        @Schema(description = "登录密码", example = "123456")
        public String password;
    }

    @Operation(summary = "管理端账号登录", description = "POST /api/login，Content-Type: application/json")
    @PostMapping(value = "/api/login", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ApiResult<Map<String, Object>> login(@RequestBody LoginRequest req) {
        if (req == null || req.username == null || req.username.trim().isEmpty()) {
            return ApiResult.fail("用户名不能为空");
        }
        if (req.password == null) {
            return ApiResult.fail("密码不能为空");
        }
        try {
            return ApiResult.ok(archiveAuthService.passportLogin(req.username.trim(), req.password));
        } catch (IllegalArgumentException e) {
            return ApiResult.fail(e.getMessage());
        } catch (Exception e) {
            return ApiResult.fail("登录失败");
        }
    }
}
