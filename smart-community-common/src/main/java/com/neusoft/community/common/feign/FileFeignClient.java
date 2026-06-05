package com.neusoft.community.common.feign;

import com.neusoft.community.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

/**
 * 文件服务 Feign 客户端
 */
@FeignClient(name = "smart-community-file", path = "/file")
public interface FileFeignClient {

    @PostMapping("/upload")
    Result<String> upload(@RequestParam("file") MultipartFile file);
}
