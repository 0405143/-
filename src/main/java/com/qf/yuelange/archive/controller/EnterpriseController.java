package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveEnterpriseService;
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

@Tag(name = "企业用户", description = "企业列表公开；申请加入、我的企业需登录")
@RestController
@RequestMapping("/api/archive/enterprise")
public class EnterpriseController {

    @Resource
    private ArchiveEnterpriseService enterpriseService;

    @Operation(summary = "企业列表", description = "公开，无需 Token")
    @GetMapping("/list")
    public ApiResult<List<Map<String, Object>>> list() {
        return ApiResult.ok(enterpriseService.list());
    }

    @Operation(summary = "申请加入企业", description = "参数 enterprise_id 必填")
    @SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
    @PostMapping("/apply")
    public ApiResult<Void> apply(
            HttpServletRequest request,
            @RequestParam("enterprise_id") Long enterpriseId,
            @RequestParam(value = "realname", required = false) String realname,
            @RequestParam(value = "mobile", required = false) String mobile,
            @RequestParam(value = "position", required = false) String position) {
        Long uid = ArchiveRequest.userId(request);
        enterpriseService.apply(uid, enterpriseId, realname, mobile, position);
        return ApiResult.ok(null);
    }

    @Operation(summary = "我的企业信息")
    @SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
    @GetMapping("/my")
    public ApiResult<Map<String, Object>> my(HttpServletRequest request) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(enterpriseService.my(uid));
    }
}
