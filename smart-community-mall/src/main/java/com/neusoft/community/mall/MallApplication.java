package com.neusoft.community.mall;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {
        "com.neusoft.community.mall",
        "com.neusoft.community.common"
})
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.neusoft.community.common.feign")
@MapperScan("com.neusoft.community.mall.mapper")
public class MallApplication {

    public static void main(String[] args) {
        SpringApplication.run(MallApplication.class, args);
        System.out.println("=================================");
        System.out.println("商城服务 (Mall) 启动成功！端口: 8083");
        System.out.println("=================================");
    }
}
