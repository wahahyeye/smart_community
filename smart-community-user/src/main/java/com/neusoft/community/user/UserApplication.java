package com.neusoft.community.user;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {
        "com.neusoft.community.user",
        "com.neusoft.community.common"
})
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.neusoft.community.common.feign")
@MapperScan("com.neusoft.community.user.mapper")
public class UserApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserApplication.class, args);
        System.out.println("=================================");
        System.out.println("用户服务 (User) 启动成功！端口: 8082");
        System.out.println("=================================");
    }
}
