package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.config.OpenApiConfig;
import com.qf.yuelange.mybatis.entity.ArcEnterpriseEntity;
import com.qf.yuelange.mybatis.entity.ArcBookEntity;
import com.qf.yuelange.mybatis.mapper.ArcEnterpriseMapper;
import com.qf.yuelange.mybatis.mapper.ArcEnterpriseBookMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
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
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/** 管理后台：企业管理（小程序 enterprise/list 数据源） */
@Tag(name = "管理端-企业", description = "管理后台企业与企业书籍绑定")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
@RequestMapping("/api/admin/enterprise")
public class AdminEnterpriseController {

    @Resource
    private ArcEnterpriseMapper arcEnterpriseMapper;
    
    @Resource
    private ArcEnterpriseBookMapper arcEnterpriseBookMapper;

    @Operation(summary = "企业列表")
    @GetMapping("/list")
    public ApiResult<List<ArcEnterpriseEntity>> list() {
        return ApiResult.ok200(arcEnterpriseMapper.selectAllForAdmin());
    }

    @Operation(summary = "企业详情")
    @GetMapping("/{id:\\d+}")
    public ApiResult<ArcEnterpriseEntity> detail(@PathVariable("id") long id) {
        ArcEnterpriseEntity e = arcEnterpriseMapper.selectById(id);
        if (e == null) {
            return ApiResult.fail("企业不存在");
        }
        return ApiResult.ok200(e);
    }

    @Operation(summary = "新建企业")
    @PostMapping
    public ApiResult<ArcEnterpriseEntity> create(@RequestBody ArcEnterpriseEntity row) {
        if (row == null) {
            return ApiResult.fail("参数不能为空");
        }
        if (row.getName() == null) {
            row.setName("");
        }
        if (row.getDescription() == null) {
            row.setDescription("");
        }
        if (row.getStatus() == null) {
            row.setStatus(1);
        }
        arcEnterpriseMapper.insert(row);
        return ApiResult.ok200(row);
    }

    @Operation(summary = "更新企业")
    @PutMapping
    public ApiResult<Void> update(@RequestBody ArcEnterpriseEntity row) {
        if (row == null || row.getId() == null) {
            return ApiResult.fail("id 不能为空");
        }
        int n = arcEnterpriseMapper.updateById(row);
        if (n == 0) {
            return ApiResult.fail("企业不存在");
        }
        return ApiResult.ok200(null);
    }

    @Operation(summary = "删除企业")
    @DeleteMapping("/{id:\\d+}")
    public ApiResult<Void> delete(@PathVariable("id") long id) {
        try {
            int n = arcEnterpriseMapper.deleteById(id);
            if (n == 0) {
                return ApiResult.fail("企业不存在");
            }
            return ApiResult.ok200(null);
        } catch (Exception e) {
            Throwable t = e;
            while (t != null) {
                if (t instanceof DataIntegrityViolationException) {
                    return ApiResult.fail("该企业下仍有员工申请记录，无法删除");
                }
                t = t.getCause();
            }
            return ApiResult.fail("删除失败");
        }
    }
    
    /**
     * 获取企业绑定的书籍列表
     */
    @Operation(summary = "企业已绑定书籍")
    @GetMapping("/{id:\\d+}/books")
    public ApiResult<List<ArcBookEntity>> getEnterpriseBooks(@PathVariable("id") long id) {
        ArcEnterpriseEntity e = arcEnterpriseMapper.selectById(id);
        if (e == null) {
            return ApiResult.fail("企业不存在");
        }
        List<ArcBookEntity> books = arcEnterpriseBookMapper.selectBooksByEnterpriseId(id);
        return ApiResult.ok200(books);
    }
    
    /**
     * 为企业绑定书籍
     */
    @Operation(summary = "绑定企业书籍", description = "请求体字段 bookIds 为书籍 ID 列表；会覆盖原绑定")
    @PostMapping("/{id:\\d+}/books")
    public ApiResult<Void> bindEnterpriseBooks(@PathVariable("id") long id, @RequestBody BookIdsRequest request) {
        ArcEnterpriseEntity e = arcEnterpriseMapper.selectById(id);
        if (e == null) {
            return ApiResult.fail("企业不存在");
        }
        
        // 先删除现有绑定
        arcEnterpriseBookMapper.deleteByEnterpriseId(id);
        
        // 批量插入新绑定
        if (request != null && request.getBookIds() != null && !request.getBookIds().isEmpty()) {
            arcEnterpriseBookMapper.batchInsert(id, request.getBookIds());
        }
        
        return ApiResult.ok200(null);
    }
    
    /**
     * 书籍 ID 列表请求
     */
    @Schema(name = "EnterpriseBookIdsRequest", description = "企业书籍绑定请求")
    public static class BookIdsRequest {
        @Schema(description = "书籍 ID 列表", example = "[1,2,3]")
        private List<Long> bookIds;
        
        public List<Long> getBookIds() {
            return bookIds;
        }
        
        public void setBookIds(List<Long> bookIds) {
            this.bookIds = bookIds;
        }
    }
}
