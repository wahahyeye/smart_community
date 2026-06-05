package com.neusoft.community.common.feign;

import com.neusoft.community.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 认证服务 Feign 客户端 - 供其他微服务调用
 */
@FeignClient(name = "smart-community-auth", path = "/auth")
public interface AuthFeignClient {

    /**
     * 获取用户信息
     */
    @GetMapping("/user/info")
    Result<?> getUserInfo(@RequestParam("userId") Long userId);

    /**
     * 获取管理员信息
     */
    @GetMapping("/admin/info")
    Result<?> getAdminInfo(@RequestParam("adminId") Long adminId);

    /**
     * 获取商家信息
     */
    @GetMapping("/merchant/info")
    Result<?> getMerchantInfo(@RequestParam("merchantId") Long merchantId);
}
