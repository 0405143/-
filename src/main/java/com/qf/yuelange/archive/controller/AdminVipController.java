package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.config.OpenApiConfig;
import com.qf.yuelange.mybatis.entity.ArcVipPackageEntity;
import com.qf.yuelange.mybatis.mapper.ArcVipPackageMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/** 管理后台：VIP 套餐（小程序 vip/packages） */
@Tag(name = "管理端-会员套餐", description = "管理后台 VIP 套餐 CRUD")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/admin/vip")
public class AdminVipController {

    @Resource
    private ArcVipPackageMapper arcVipPackageMapper;

    @Operation(summary = "套餐列表")
    @GetMapping("/list")
    public ApiResult<List<ArcVipPackageEntity>> list() {
        return ApiResult.ok200(arcVipPackageMapper.selectAllForAdmin());
    }

    @Operation(summary = "套餐详情")
    @GetMapping("/{id:\\d+}")
    public ApiResult<ArcVipPackageEntity> detail(@PathVariable("id") int id) {
        ArcVipPackageEntity e = arcVipPackageMapper.selectByIdForAdmin(id);
        if (e == null) {
            return ApiResult.fail("套餐不存在");
        }
        return ApiResult.ok200(e);
    }

    @Operation(summary = "新建套餐")
    @PostMapping
    public ApiResult<ArcVipPackageEntity> create(@RequestBody ArcVipPackageEntity row) {
        if (row == null) {
            return ApiResult.fail("参数不能为空");
        }
        if (row.getDays() == null) {
            row.setDays(0);
        }
        if (row.getMonths() == null) {
            row.setMonths(0);
        }
        if (row.getSort() == null) {
            row.setSort(0);
        }
        if (row.getStatus() == null) {
            row.setStatus(1);
        }
        arcVipPackageMapper.insert(row);
        return ApiResult.ok200(row);
    }

    @Operation(summary = "更新套餐")
    @PutMapping
    public ApiResult<Void> update(@RequestBody ArcVipPackageEntity row) {
        if (row == null || row.getId() == null) {
            return ApiResult.fail("id 不能为空");
        }
        int n = arcVipPackageMapper.updateById(row);
        if (n == 0) {
            return ApiResult.fail("套餐不存在");
        }
        return ApiResult.ok200(null);
    }

    @Operation(summary = "删除套餐")
    @DeleteMapping("/{id:\\d+}")
    public ApiResult<Void> delete(@PathVariable("id") int id) {
        try {
            int n = arcVipPackageMapper.deleteById(id);
            if (n == 0) {
                return ApiResult.fail("套餐不存在");
            }
            return ApiResult.ok200(null);
        } catch (Exception e) {
            return ApiResult.fail("删除失败，可能存在订单引用");
        }
    }
}
