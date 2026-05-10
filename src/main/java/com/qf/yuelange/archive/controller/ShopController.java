package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveVipShopService;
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

@Tag(name = "商城与订单", description = "VIP/单本下单与订单查询，需登录")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/archive/shop")
public class ShopController {

    @Resource
    private ArchiveVipShopService vipShopService;

    @Operation(summary = "创建 VIP 订单", description = "参数 package_id")
    @PostMapping("/createVipOrder")
    public ApiResult<Map<String, Object>> createVipOrder(
            HttpServletRequest request,
            @RequestParam("package_id") int packageId) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(vipShopService.createVipOrder(uid, packageId));
    }

    @Operation(summary = "创建单本购书订单", description = "参数 book_id")
    @PostMapping("/createBookOrder")
    public ApiResult<Map<String, Object>> createBookOrder(
            HttpServletRequest request,
            @RequestParam("book_id") Long bookId) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(vipShopService.createBookOrder(uid, bookId));
    }

    /** 单本购书已支付订单列表（需登录） */
    @Operation(summary = "单本购书已支付订单列表")
    @GetMapping("/bookOrders")
    public ApiResult<List<Map<String, Object>>> bookOrders(HttpServletRequest request) {
        Long uid = ArchiveRequest.userId(request);
        return ApiResult.ok(vipShopService.listBookOrders(uid));
    }
}
