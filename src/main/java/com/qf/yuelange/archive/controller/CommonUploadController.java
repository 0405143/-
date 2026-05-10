package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.ArchiveUploadService;
import com.qf.yuelange.config.OpenApiConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.LinkedHashMap;
import java.util.Map;

@Tag(name = "文件上传", description = "需登录；multipart 表单字段名 file")
@SecurityRequirement(name = OpenApiConfig.TOKEN_SCHEME)
@RestController
public class CommonUploadController {

    @Resource
    private ArchiveUploadService uploadService;

    /**
     * 与 FastAdmin 文档路径一致：/api/common/upload；同时提供 /api/archive/common/upload。
     */
    @Operation(summary = "上传文件", description = "Content-Type: multipart/form-data，字段 file（二进制）")
    @PostMapping(value = {"/api/common/upload", "/api/archive/common/upload"}, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResult<Map<String, String>> upload(HttpServletRequest request,
                                                 @RequestParam("file") MultipartFile file)
            throws Exception {
        Map<String, String> saved = uploadService.save(file);
        String base = ArchiveRequest.publicBase(request);
        String path = saved.get("url");
        String full = base + path;
        Map<String, String> data = new LinkedHashMap<>();
        data.put("url", path);
        data.put("fullurl", full);
        return ApiResult.ok(data);
    }
}
