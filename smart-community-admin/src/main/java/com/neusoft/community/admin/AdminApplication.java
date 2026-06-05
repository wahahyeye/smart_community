package com.neusoft.community.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {
        "com.neusoft.community.admin",
        "com.neusoft.community.common"
})
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.neusoft.community.common.feign")
public class AdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(AdminApplication.class, args);
        System.out.println("=================================");
        System.out.println("管理服务 (Admin) 启动成功！端口: 8085");
        System.out.println("=================================");
    }
}
