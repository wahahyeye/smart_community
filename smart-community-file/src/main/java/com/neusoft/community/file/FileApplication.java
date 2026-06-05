package com.neusoft.community.file;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(scanBasePackages = {
        "com.neusoft.community.file",
        "com.neusoft.community.common"
})
@EnableDiscoveryClient
public class FileApplication {
    public static void main(String[] args) {
        SpringApplication.run(FileApplication.class, args);
        System.out.println("=================================");
        System.out.println("文件服务 (File) 启动成功！端口: 8086");
        System.out.println("=================================");
    }
}
