package com.neusoft.community.auth.controller;

import com.neusoft.community.auth.entity.Admin;
import com.neusoft.community.auth.entity.Merchant;
import com.neusoft.community.auth.entity.User;
import com.neusoft.community.auth.service.AuthService;
import com.neusoft.community.common.Result;
import com.neusoft.community.common.annotation.NoAuth;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 认证服务控制器
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // ==================== 用户认证 ====================

    @NoAuth
    @PostMapping("/user/register")
    public Result<Map<String, Object>> userRegister(@RequestBody Map<String, String> params) {
        User user = authService.registerUser(
                params.get("username"),
                params.get("password"),
                params.get("phone"),
                params.get("email")
        );
        Map<String, Object> data = new HashMap<>();
        data.put("userId", user.getId());
        data.put("username", user.getUsername());
        return Result.success("注册成功", data);
    }

    @NoAuth
    @PostMapping("/user/login")
    public Result<Map<String, Object>> userLogin(@RequestBody Map<String, String> params) {
        String token = authService.loginUser(params.get("username"), params.get("password"));
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        return Result.success("登录成功", data);
    }

    @GetMapping("/user/info")
    public Result<User> getUserInfo(@RequestParam("userId") Long userId) {
        return Result.success(authService.getUserById(userId));
    }

    @PostMapping("/user/change-password")
    public Result<String> changeUserPassword(@RequestAttribute("userId") Long userId,
                                              @RequestBody Map<String, String> params) {
        authService.changePassword(userId, params.get("oldPassword"), params.get("newPassword"), "USER");
        return Result.success("密码修改成功");
    }

    // ==================== 管理员认证 ====================

    @NoAuth
    @PostMapping("/admin/login")
    public Result<Map<String, Object>> adminLogin(@RequestBody Map<String, String> params) {
        String token = authService.loginAdmin(params.get("username"), params.get("password"));
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        return Result.success("登录成功", data);
    }

    @GetMapping("/admin/info")
    public Result<Admin> getAdminInfo(@RequestParam("adminId") Long adminId) {
        return Result.success(authService.getAdminById(adminId));
    }

    // ==================== 商家认证 ====================

    @NoAuth
    @PostMapping("/merchant/register")
    public Result<Map<String, Object>> merchantRegister(@RequestBody Map<String, String> params) {
        Merchant merchant = authService.registerMerchant(
                params.get("storeName"),
                params.get("username"),
                params.get("password"),
                params.get("phone"),
                params.get("address")
        );
        Map<String, Object> data = new HashMap<>();
        data.put("merchantId", merchant.getId());
        data.put("storeName", merchant.getStoreName());
        return Result.success("注册成功", data);
    }

    @NoAuth
    @PostMapping("/merchant/login")
    public Result<Map<String, Object>> merchantLogin(@RequestBody Map<String, String> params) {
        String token = authService.loginMerchant(params.get("username"), params.get("password"));
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        return Result.success("登录成功", data);
    }

    @GetMapping("/merchant/info")
    public Result<Merchant> getMerchantInfo(@RequestParam("merchantId") Long merchantId) {
        return Result.success(authService.getMerchantById(merchantId));
    }

    // ==================== 通用 ====================

    @PostMapping("/logout")
    public Result<String> logout(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        authService.logout(token);
        return Result.success("退出成功");
    }
}
