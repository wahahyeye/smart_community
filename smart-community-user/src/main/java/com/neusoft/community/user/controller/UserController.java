package com.neusoft.community.user.controller;

import com.neusoft.community.common.Result;
import com.neusoft.community.common.annotation.NoAuth;
import com.neusoft.community.user.entity.UserProfile;
import com.neusoft.community.user.entity.WalletTransaction;
import com.neusoft.community.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 用户服务控制器
 */
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 获取用户信息
     */
    @GetMapping("/profile")
    public Result<UserProfile> getProfile(@RequestAttribute("userId") Long userId) {
        return Result.success(userService.getProfile(userId));
    }

    /**
     * 更新用户信息
     */
    @PutMapping("/profile")
    public Result<UserProfile> updateProfile(@RequestAttribute("userId") Long userId,
                                              @RequestBody UserProfile profile) {
        return Result.success(userService.updateProfile(userId, profile));
    }

    /**
     * 获取钱包信息
     */
    @GetMapping("/wallet")
    public Result<?> getWallet(@RequestAttribute("userId") Long userId) {
        return userService.getWallet(userId);
    }

    /**
     * 钱包充值
     */
    @PostMapping("/wallet/recharge")
    public Result<?> recharge(@RequestAttribute("userId") Long userId,
                              @RequestBody Map<String, Object> params) {
        BigDecimal amount = new BigDecimal(params.get("amount").toString());
        return userService.recharge(userId, amount);
    }

    /**
     * 钱包扣款（支持 Feign 内部调用和网关外部调用）
     */
    @NoAuth
    @PostMapping("/wallet/deduct")
    public Result<?> deduct(@RequestAttribute(value = "userId", required = false) Long userId,
                            @RequestBody Map<String, Object> params) {
        if (userId == null) {
            userId = ((Number) params.get("userId")).longValue();
        }
        BigDecimal amount = new BigDecimal(params.get("amount").toString());
        return userService.deduct(userId, amount);
    }

    /**
     * 获取钱包交易明细
     */
    @GetMapping("/wallet/transactions")
    public Result<List<WalletTransaction>> getTransactions(@RequestAttribute("userId") Long userId) {
        return Result.success(userService.getTransactions(userId));
    }
}
