package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.config.OpenApiConfig;
import com.qf.yuelange.mybatis.entity.ArcUserEntity;
import com.qf.yuelange.mybatis.mapper.ArcUserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理后台用户管理（需登录 Token）。
 */
@Tag(name = "管理端-用户", description = "管理后台用户列表与删除")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/user")
public class AdminUserController {

    private static final int MAX_PAGE_SIZE = 100;

    @Resource
    private ArcUserMapper arcUserMapper;

    @Operation(summary = "用户分页列表")
    @GetMapping("/list")
    public ApiResult<Map<String, Object>> list(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "pageSize", defaultValue = "10") int pageSize) {
        if (page < 1) {
            page = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        if (pageSize > MAX_PAGE_SIZE) {
            pageSize = MAX_PAGE_SIZE;
        }
        long total = arcUserMapper.countAll();
        int offset = (page - 1) * pageSize;
        List<ArcUserEntity> rows = arcUserMapper.selectPage(offset, pageSize);
        List<Map<String, Object>> list = new ArrayList<>();
        for (ArcUserEntity e : rows) {
            list.add(toSafeRow(e));
        }
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("list", list);
        data.put("total", total);
        data.put("page", page);
        data.put("pageSize", pageSize);
        return ApiResult.ok200(data);
    }

    @Operation(summary = "删除用户")
    @DeleteMapping("/{id}")
    public ApiResult<Void> delete(@PathVariable("id") long id) {
        if (id <= 0) {
            return ApiResult.fail("无效的用户 id");
        }
        try {
            int n = arcUserMapper.deleteById(id);
            if (n == 0) {
                return ApiResult.fail("用户不存在或已删除");
            }
            return ApiResult.ok200(null);
        } catch (Exception e) {
            Throwable t = e;
            while (t != null) {
                if (t instanceof DataIntegrityViolationException) {
                    return ApiResult.fail("该用户存在订单等关联数据，无法删除");
                }
                t = t.getCause();
            }
            return ApiResult.fail("删除失败");
        }
    }

    private static Map<String, Object> toSafeRow(ArcUserEntity e) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", e.getId());
        m.put("loginAccount", e.getLoginAccount());
        m.put("nickname", e.getNickname());
        m.put("avatar", e.getAvatar());
        m.put("lang", e.getLang());
        m.put("openid", e.getOpenid());
        m.put("vipExpireTime", e.getVipExpireTime());
        m.put("status", e.getStatus());
        m.put("createTime", e.getCreateTime() == null ? null : e.getCreateTime().toString());
        m.put("updateTime", e.getUpdateTime() == null ? null : e.getUpdateTime().toString());
        return m;
    }
}
