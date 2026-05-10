package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@Tag(name = "通行证", description = "账号密码登录等")
@RestController
@RequestMapping("/api/archive/passport")
public class PassportController {

    @Resource
    private ArchiveAuthService archiveAuthService;

    @Operation(summary = "账号密码登录", description = "参数 account、password（常用为 x-www-form-urlencoded 表单或 Query）；成功返回含 token 等")
    @PostMapping("/login")
    public ApiResult<Map<String, Object>> login(
            @RequestParam("account") String account,
            @RequestParam("password") String password) {
        return ApiResult.ok(archiveAuthService.passportLogin(account, password));
    }
}
