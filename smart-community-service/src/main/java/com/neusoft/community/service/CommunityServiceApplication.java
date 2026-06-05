package com.neusoft.community.service;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {
        "com.neusoft.community.service",
        "com.neusoft.community.common"
})
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.neusoft.community.common.feign")
@MapperScan("com.neusoft.community.service.mapper")
public class CommunityServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CommunityServiceApplication.class, args);
        System.out.println("=================================");
        System.out.println("社区服务 (Community) 启动成功！端口: 8084");
        System.out.println("=================================");
    }
}
