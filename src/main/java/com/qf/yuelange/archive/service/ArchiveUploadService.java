package com.qf.yuelange.archive.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class ArchiveUploadService {

    @Value("${archive.upload.dir:uploads}")
    private String uploadDir;

    @PostConstruct
    public void init() throws IOException {
        Path p = Paths.get(uploadDir);
        if (!Files.exists(p)) {
            Files.createDirectories(p);
        }
    }

    public Map<String, String> save(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("请选择文件");
        }
        String ext = "";
        String original = file.getOriginalFilename();
        if (original != null && original.contains(".")) {
            ext = original.substring(original.lastIndexOf('.'));
        }
        String name = UUID.randomUUID().toString().replace("-", "") + ext;
        Path target = Paths.get(uploadDir).resolve(name);
        Files.copy(file.getInputStream(), target);
        String path = "/uploads/" + name;
        Map<String, String> m = new LinkedHashMap<>();
        m.put("url", path);
        m.put("fullurl", path);
        return m;
    }
}
