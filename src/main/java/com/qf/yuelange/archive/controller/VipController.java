package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveVipShopService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Tag(name = "VIP 套餐", description = "套餐列表公开")
@RestController
@RequestMapping("/api/archive/vip")
public class VipController {

    @Resource
    private ArchiveVipShopService vipShopService;

    @Operation(summary = "VIP 套餐列表", description = "公开，无需 Token")
    @GetMapping("/packages")
    public ApiResult<List<Map<String, Object>>> packages() {
        return ApiResult.ok(vipShopService.packages());
    }
}
