package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.admin.AdminStatsCharts;
import com.qf.yuelange.archive.admin.AdminStatsOverview;
import com.qf.yuelange.archive.service.AdminStatsService;
import com.qf.yuelange.config.OpenApiConfig;
import com.qf.yuelange.mybatis.mapper.AdminStatsMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 管理后台：运营数据概览（与小程序共用库表统计）。
 */
@Tag(name = "管理端-运营统计", description = "管理后台运营总览与图表")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/admin/stats")
public class AdminStatsController {

    @Resource
    private AdminStatsMapper adminStatsMapper;

    @Resource
    private AdminStatsService adminStatsService;

    @Operation(summary = "运营总览")
    @GetMapping("/overview")
    public ApiResult<AdminStatsOverview> overview() {
        return ApiResult.ok200(adminStatsMapper.selectOverview());
    }

    @Operation(summary = "运营图表")
    @GetMapping("/charts")
    public ApiResult<AdminStatsCharts> charts() {
        return ApiResult.ok200(adminStatsService.loadCharts());
    }
}
