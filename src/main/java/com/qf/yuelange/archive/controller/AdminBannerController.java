package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.config.OpenApiConfig;
import com.qf.yuelange.mybatis.entity.ArcReadingBannerEntity;
import com.qf.yuelange.mybatis.mapper.ArcReadingBannerMapper;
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

/** 管理后台：首页轮播（小程序 reading/banners） */
@Tag(name = "管理端-轮播图", description = "管理后台首页轮播 CRUD")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/admin/banner")
public class AdminBannerController {

    @Resource
    private ArcReadingBannerMapper arcReadingBannerMapper;

    @Operation(summary = "轮播列表", description = "获取所有轮播图列表")
    @GetMapping("/list")
    public ApiResult<List<ArcReadingBannerEntity>> list() {
        return ApiResult.ok200(arcReadingBannerMapper.selectAllForAdmin());
    }

    @Operation(summary = "新建轮播", description = "创建新的轮播图")
    @PostMapping
    public ApiResult<ArcReadingBannerEntity> create(@RequestBody ArcReadingBannerEntity row) {
        if (row == null) {
            return ApiResult.fail("参数不能为空");
        }
        if (row.getImage() == null) {
            row.setImage("");
        }
        if (row.getBookId() == null) {
            row.setBookId(0L);
        }
        if (row.getSort() == null) {
            row.setSort(0);
        }
        if (row.getStatus() == null) {
            row.setStatus(1);
        }
        arcReadingBannerMapper.insert(row);
        return ApiResult.ok200(row);
    }

    @Operation(summary = "更新轮播")
    @PutMapping
    public ApiResult<Void> update(@RequestBody ArcReadingBannerEntity row) {
        if (row == null || row.getId() == null) {
            return ApiResult.fail("id 不能为空");
        }
        int n = arcReadingBannerMapper.updateById(row);
        if (n == 0) {
            return ApiResult.fail("记录不存在");
        }
        return ApiResult.ok200(null);
    }

    @Operation(summary = "删除轮播")
    @DeleteMapping("/{id}")
    public ApiResult<Void> delete(@PathVariable("id") long id) {
        int n = arcReadingBannerMapper.deleteById(id);
        if (n == 0) {
            return ApiResult.fail("记录不存在");
        }
        return ApiResult.ok200(null);
    }
}
