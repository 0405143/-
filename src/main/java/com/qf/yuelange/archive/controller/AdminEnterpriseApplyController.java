package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.config.OpenApiConfig;
import com.qf.yuelange.mybatis.entity.ArcEnterpriseApplyEntity;
import com.qf.yuelange.mybatis.mapper.ArcEnterpriseApplyMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/** 管理后台：企业员工申请审核 */
@Tag(name = "管理端-企业申请", description = "企业员工申请审核")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/admin/enterprise-apply")
public class AdminEnterpriseApplyController {

    @Resource
    private ArcEnterpriseApplyMapper arcEnterpriseApplyMapper;

    @Schema(name = "EnterpriseApplyReviewRequest", description = "企业申请审核请求")
    public static class ReviewRequest {
        @Schema(description = "申请 ID", example = "12")
        public Long id;
        @Schema(description = "审核状态：1=通过，2=拒绝", example = "1")
        public Integer status;
    }

    @Operation(summary = "申请列表")
    @GetMapping("/list")
    public ApiResult<List<Map<String, Object>>> list() {
        return ApiResult.ok200(arcEnterpriseApplyMapper.selectAdminList());
    }

    /**
     * 审核：body 含 id（申请主键）、status（1 通过，2 拒绝）
     */
    @Operation(summary = "审核申请", description = "请求体字段：id、status（1=通过，2=拒绝）")
    @PostMapping("/review")
    public ApiResult<Void> review(@RequestBody ReviewRequest body) {
        if (body == null) {
            return ApiResult.fail("参数不能为空");
        }
        Object idObj = body.id;
        Object stObj = body.status;
        if (idObj == null || stObj == null) {
            return ApiResult.fail("id 与 status 不能为空");
        }
        long id;
        int status;
        try {
            id = Long.parseLong(String.valueOf(idObj).trim());
            status = Integer.parseInt(String.valueOf(stObj).trim());
        } catch (NumberFormatException e) {
            return ApiResult.fail("id 或 status 格式错误");
        }
        if (id <= 0) {
            return ApiResult.fail("id 无效");
        }
        if (status != 1 && status != 2) {
            return ApiResult.fail("status 仅支持 1（通过）或 2（拒绝）");
        }
        ArcEnterpriseApplyEntity ex = arcEnterpriseApplyMapper.selectById(id);
        if (ex == null) {
            return ApiResult.fail("申请不存在");
        }
        Integer cur = ex.getStatus();
        if (cur == null || cur != 0) {
            return ApiResult.fail("仅「待审核」记录可在此审核");
        }
        int n = arcEnterpriseApplyMapper.updateStatusById(id, status);
        if (n == 0) {
            return ApiResult.fail("更新失败");
        }
        return ApiResult.ok200(null);
    }
}
