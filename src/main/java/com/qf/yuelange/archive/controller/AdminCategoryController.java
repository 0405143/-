package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.utils.CategoryTreeBuilder;
import com.qf.yuelange.archive.vo.CategoryTree;
import com.qf.yuelange.config.OpenApiConfig;
import com.qf.yuelange.mybatis.entity.ArcBookCategoryEntity;
import com.qf.yuelange.mybatis.mapper.ArcBookCategoryMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/** 管理后台：图书分类（小程序 reading/categories） */
@Tag(name = "管理端-图书分类", description = "管理后台图书分类 CRUD")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/admin/category")
public class AdminCategoryController {

    @Resource
    private ArcBookCategoryMapper arcBookCategoryMapper;

    @Operation(summary = "分类列表")
    @GetMapping("/list")
    public ApiResult<List<ArcBookCategoryEntity>> list(@RequestParam(value = "pid", required = false) Long pid) {
        List<ArcBookCategoryEntity> categories = arcBookCategoryMapper.selectAllForAdmin();
        if (pid != null) {
            // Filter categories by parent ID
            categories = categories.stream()
                    .filter(c -> c.getPid() != null && c.getPid().equals(pid))
                    .collect(java.util.stream.Collectors.toList());
        }
        return ApiResult.ok200(categories);
    }

    @Operation(summary = "分类树")
    @GetMapping("/tree")
    public ApiResult<List<CategoryTree>> tree() {
        List<ArcBookCategoryEntity> categories = arcBookCategoryMapper.selectAllForAdmin();
        List<CategoryTree> tree = CategoryTreeBuilder.buildTree(categories);
        return ApiResult.ok200(tree);
    }

    @Operation(summary = "分类详情")
    @GetMapping("/{id:\\d+}")
    public ApiResult<ArcBookCategoryEntity> detail(@PathVariable("id") long id) {
        ArcBookCategoryEntity e = arcBookCategoryMapper.selectById(id);
        if (e == null) {
            return ApiResult.fail("分类不存在");
        }
        return ApiResult.ok200(e);
    }

    @Operation(summary = "新建分类")
    @PostMapping
    public ApiResult<ArcBookCategoryEntity> create(@RequestBody ArcBookCategoryEntity row) {
        if (row == null) {
            return ApiResult.fail("参数不能为空");
        }
        if (row.getName() == null) {
            row.setName("");
        }
        if (row.getImage() == null) {
            row.setImage("");
        }
        if (row.getBanner() == null) {
            row.setBanner("");
        }
        if (row.getSort() == null) {
            row.setSort(0);
        }
        if (row.getStatus() == null) {
            row.setStatus(1);
        }
        arcBookCategoryMapper.insert(row);
        return ApiResult.ok200(row);
    }

    @Operation(summary = "更新分类")
    @PutMapping
    public ApiResult<Void> update(@RequestBody ArcBookCategoryEntity row) {
        if (row == null || row.getId() == null) {
            return ApiResult.fail("id 不能为空");
        }
        int n = arcBookCategoryMapper.updateById(row);
        if (n == 0) {
            return ApiResult.fail("分类不存在");
        }
        return ApiResult.ok200(null);
    }

    @Operation(summary = "删除分类")
    @DeleteMapping("/{id:\\d+}")
    public ApiResult<Void> delete(@PathVariable("id") long id) {
        try {
            int n = arcBookCategoryMapper.deleteById(id);
            if (n == 0) {
                return ApiResult.fail("分类不存在");
            }
            return ApiResult.ok200(null);
        } catch (Exception e) {
            Throwable t = e;
            while (t != null) {
                if (t instanceof DataIntegrityViolationException) {
                    return ApiResult.fail("分类下仍有图书或其他关联，无法删除");
                }
                t = t.getCause();
            }
            return ApiResult.fail("删除失败");
        }
    }
}
