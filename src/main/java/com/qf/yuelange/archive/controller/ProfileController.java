package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveProfileService;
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
import java.util.Map;

@Tag(name = "个人中心", description = "需登录；在 Swagger UI 中 Authorize 填写 Token")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/archive/profile")
public class ProfileController {

    @Resource
    private ArchiveProfileService profileService;

    @Operation(summary = "个人中心首页数据")
    @GetMapping("/index")
    public ApiResult<Map<String, Object>> index(HttpServletRequest request) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(profileService.index(uid));
    }

    @Operation(summary = "更新资料", description = "nickname、avatar、lang 均为可选")
    @PostMapping("/update")
    public ApiResult<Void> update(
            HttpServletRequest request,
            @RequestParam(value = "nickname", required = false) String nickname,
            @RequestParam(value = "avatar", required = false) String avatar,
            @RequestParam(value = "lang", required = false) String lang) {
        Long uid = ArchiveRequest.userId(request);
        profileService.update(uid, nickname, avatar, lang);
        return ApiResult.ok(null);
    }
}
