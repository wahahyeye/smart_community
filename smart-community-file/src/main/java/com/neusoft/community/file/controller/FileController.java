package com.neusoft.community.file.controller;

import com.neusoft.community.common.Result;
import com.neusoft.community.common.annotation.NoAuth;
import com.neusoft.community.common.util.MinioUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

/**
 * 文件服务控制器 - 统一文件上传/下载
 */
@Slf4j
@RestController
@RequestMapping("/file")
@RequiredArgsConstructor
public class FileController {

    private final MinioUtil minioUtil;

    /**
     * 上传文件（网关已验证认证，此处无需重复校验）
     * 返回网关代理地址，避免浏览器直接访问 MinIO 端口
     */
    @NoAuth
    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return Result.fail("请选择要上传的文件");
        }
        try {
            String originalName = file.getOriginalFilename();
            String suffix = originalName != null && originalName.contains(".")
                    ? originalName.substring(originalName.lastIndexOf("."))
                    : "";
            String fileName = "community/" + UUID.randomUUID().toString().replace("-", "") + suffix;
            minioUtil.upload(file, fileName);
            log.info("文件上传成功: {} -> {}", originalName, fileName);
            // 返回网关代理地址，前端通过网关访问图片
            return Result.success("/api/file/render/" + fileName);
        } catch (Exception e) {
            log.error("文件上传失败: {}", e.getMessage(), e);
            return Result.fail("文件上传失败: " + e.getMessage());
        }
    }

    /**
     * 渲染/显示文件（用于 img 标签直接加载，无需认证）
     * 通过网关代理文件内容，避免浏览器跨端口访问 MinIO
     */
    @NoAuth
    @GetMapping("/render/**")
    public void render(jakarta.servlet.http.HttpServletRequest request, HttpServletResponse response) {
        String uri = request.getRequestURI();
        String fileName = uri.substring(uri.indexOf("/render/") + 8);
        try {
            response.setHeader("Cache-Control", "public, max-age=86400");
            minioUtil.preview(response, fileName);
        } catch (Exception e) {
            log.error("文件渲染失败: {} -> {}", fileName, e.getMessage());
            response.setStatus(404);
        }
    }

    /**
     * 下载文件
     */
    @NoAuth
    @GetMapping("/download/**")
    public void download(jakarta.servlet.http.HttpServletRequest request, HttpServletResponse response) {
        String uri = request.getRequestURI();
        String fileName = uri.substring(uri.indexOf("/download/") + 10);
        minioUtil.download(response, fileName);
    }

    /**
     * 删除文件
     */
    @DeleteMapping("/delete/{fileName}")
    public Result<String> delete(@PathVariable String fileName) {
        minioUtil.delete(fileName);
        return Result.success("删除成功");
    }

    /**
     * 获取文件访问 URL
     */
    @GetMapping("/url/{fileName}")
    public Result<String> getFileUrl(@PathVariable String fileName) {
        String url = minioUtil.getFileUrl(fileName);
        return Result.success(url);
    }
}
