package com.neusoft.community.file.controller;

import com.neusoft.community.common.Result;
import com.neusoft.community.common.util.MinioUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

/**
 * 文件服务控制器 - 统一文件上传/下载
 */
@RestController
@RequestMapping("/file")
@RequiredArgsConstructor
public class FileController {

    private final MinioUtil minioUtil;

    /**
     * 上传文件
     */
    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile file) {
        String originalName = file.getOriginalFilename();
        String suffix = originalName != null && originalName.contains(".")
                ? originalName.substring(originalName.lastIndexOf("."))
                : "";
        String fileName = "community/" + UUID.randomUUID().toString().replace("-", "") + suffix;
        minioUtil.upload(file, fileName);
        String url = minioUtil.getFileUrl(fileName);
        return Result.success(url);
    }

    /**
     * 下载文件
     */
    @GetMapping("/download/{fileName}")
    public void download(@PathVariable String fileName, HttpServletResponse response) {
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
