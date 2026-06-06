package com.neusoft.community.common.feign;

import com.neusoft.community.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

/**
 * 用户服务 Feign 客户端 - 供其他微服务调用
 */
@FeignClient(name = "smart-community-user", path = "/user")
public interface UserFeignClient {

    /**
     * 钱包扣款（内部调用，验证余额并在成功时扣除）
     */
    @PostMapping("/wallet/deduct")
    Result<?> deduct(@RequestBody Map<String, Object> params);
}
