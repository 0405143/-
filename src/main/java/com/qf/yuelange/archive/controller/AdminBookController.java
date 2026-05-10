package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.config.OpenApiConfig;
import com.qf.yuelange.mybatis.entity.ArcBookEntity;
import com.qf.yuelange.mybatis.mapper.ArcBookMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 管理后台：图书（小程序 reading/bookList、bookDetail 等数据源） */
@Tag(name = "管理端-图书", description = "管理后台图书 CRUD")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/admin/book")
public class AdminBookController {

    private static final int MAX_PAGE_SIZE = 100;

    @Resource
    private ArcBookMapper arcBookMapper;

    @Operation(summary = "图书分页列表")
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
        long total = arcBookMapper.countAll();
        int offset = (page - 1) * pageSize;
        List<ArcBookEntity> list = arcBookMapper.selectAdminPage(offset, pageSize);
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("list", list);
        data.put("total", total);
        data.put("page", page);
        data.put("pageSize", pageSize);
        return ApiResult.ok200(data);
    }

    @Operation(summary = "图书详情")
    @GetMapping("/{id:\\d+}")
    public ApiResult<ArcBookEntity> detail(@PathVariable("id") long id) {
        ArcBookEntity e = arcBookMapper.selectByIdAny(id);
        if (e == null) {
            return ApiResult.fail("书籍不存在");
        }
        return ApiResult.ok200(e);
    }

    @Operation(summary = "更新图书")
    @PutMapping
    public ApiResult<Void> update(@RequestBody ArcBookEntity row) {
        if (row == null || row.getId() == null) {
            return ApiResult.fail("id 不能为空");
        }
        ArcBookEntity db = arcBookMapper.selectByIdAny(row.getId());
        if (db == null) {
            return ApiResult.fail("书籍不存在");
        }
        if (row.getCategoryId() == null) {
            row.setCategoryId(db.getCategoryId());
        }
        if (row.getTitle() == null) {
            row.setTitle(db.getTitle());
        }
        if (row.getDisplayTitle() == null) {
            row.setDisplayTitle(db.getDisplayTitle());
        }
        if (row.getIntro() == null) {
            row.setIntro(db.getIntro());
        }
        if (row.getDisplayIntro() == null) {
            row.setDisplayIntro(db.getDisplayIntro());
        }
        if (row.getCover() == null) {
            row.setCover(db.getCover());
        }
        if (row.getPrice() == null) {
            row.setPrice(db.getPrice());
        }
        if (row.getReadCount() == null) {
            row.setReadCount(db.getReadCount());
        }
        if (row.getAuthor() == null) {
            row.setAuthor(db.getAuthor());
        }
        if (row.getTotalPages() == null) {
            row.setTotalPages(db.getTotalPages());
        }
        if (row.getMaxReadablePage() == null) {
            row.setMaxReadablePage(db.getMaxReadablePage());
        }
        if (row.getCanReadFull() == null) {
            row.setCanReadFull(db.getCanReadFull());
        }
        if (row.getStatus() == null) {
            row.setStatus(db.getStatus());
        }
        arcBookMapper.updateById(row);
        return ApiResult.ok200(null);
    }

    @Operation(summary = "新建图书")
    @PostMapping
    public ApiResult<ArcBookEntity> create(@RequestBody ArcBookEntity row) {
        if (row == null) {
            return ApiResult.fail("参数不能为空");
        }
        if (row.getCategoryId() == null || row.getCategoryId() <= 0) {
            return ApiResult.fail("请选择有效分类");
        }
        if (row.getTitle() == null) {
            row.setTitle("");
        }
        if (row.getDisplayTitle() == null || row.getDisplayTitle().isEmpty()) {
            row.setDisplayTitle(row.getTitle());
        }
        if (row.getIntro() == null) {
            row.setIntro("");
        }
        if (row.getDisplayIntro() == null || row.getDisplayIntro().isEmpty()) {
            row.setDisplayIntro(row.getIntro());
        }
        if (row.getCover() == null) {
            row.setCover("");
        }
        if (row.getPrice() == null) {
            row.setPrice(java.math.BigDecimal.ZERO);
        }
        if (row.getReadCount() == null) {
            row.setReadCount(0);
        }
        if (row.getAuthor() == null) {
            row.setAuthor("");
        }
        if (row.getTotalPages() == null || row.getTotalPages() <= 0) {
            row.setTotalPages(1);
        }
        if (row.getMaxReadablePage() == null || row.getMaxReadablePage() <= 0) {
            if (row.getPrice() != null && row.getPrice().compareTo(java.math.BigDecimal.ZERO) > 0) {
                row.setMaxReadablePage(Math.min(5, row.getTotalPages()));
            } else {
                row.setMaxReadablePage(row.getTotalPages());
            }
        }
        if (row.getCanReadFull() == null) {
            row.setCanReadFull(false);
        }
        if (row.getStatus() == null) {
            row.setStatus(1);
        }
        try {
            arcBookMapper.insert(row);
            return ApiResult.ok200(row);
        } catch (Exception e) {
            Throwable t = e;
            while (t != null) {
                if (t instanceof DataIntegrityViolationException) {
                    return ApiResult.fail("分类不存在或数据不合法，请检查分类 ID");
                }
                t = t.getCause();
            }
            return ApiResult.fail("新增失败");
        }
    }

    @Operation(summary = "删除图书")
    @DeleteMapping("/{id:\\d+}")
    public ApiResult<Void> delete(@PathVariable("id") long id) {
        ArcBookEntity db = arcBookMapper.selectByIdAny(id);
        if (db == null) {
            return ApiResult.fail("书籍不存在");
        }
        try {
            int n = arcBookMapper.deleteById(id);
            if (n == 0) {
                return ApiResult.fail("删除失败");
            }
            return ApiResult.ok200(null);
        } catch (Exception e) {
            Throwable t = e;
            while (t != null) {
                if (t instanceof DataIntegrityViolationException) {
                    return ApiResult.fail("该书存在订单、轮播或其他关联，无法删除");
                }
                t = t.getCause();
            }
            return ApiResult.fail("删除失败");
        }
    }
}
