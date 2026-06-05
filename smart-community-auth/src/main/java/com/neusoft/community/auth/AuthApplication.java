package com.neusoft.community.auth;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(scanBasePackages = {
        "com.neusoft.community.auth",
        "com.neusoft.community.common"
})
@EnableDiscoveryClient
@MapperScan("com.neusoft.community.auth.mapper")
public class AuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class, args);
        System.out.println("=================================");
        System.out.println("认证服务 (Auth) 启动成功！端口: 8081");
        System.out.println("=================================");
    }
}
