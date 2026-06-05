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
import java.util.List;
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
        String username = params.get("username");
        String password = params.get("password");
        // 兼容前端可能用 phone 字段传用户名
        if (username == null || username.isEmpty()) {
            username = params.get("phone");
        }
        String token = authService.loginUser(username, password);
        User user = authService.getUserByUsername(username);
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("userId", user.getId());
        data.put("username", user.getUsername());
        data.put("phone", user.getPhone());
        data.put("name", user.getUsername());
        return Result.success("登录成功", data);
    }

    @GetMapping("/user/info")
    public Result<User> getUserInfo(@RequestParam("userId") Long userId) {
        return Result.success(authService.getUserById(userId));
    }

    @PutMapping("/user/info")
    public Result<User> updateUserInfo(@RequestAttribute("userId") Long userId,
                                        @RequestBody User data) {
        return Result.success(authService.updateUser(userId, data));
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
        String username = params.get("username");
        String password = params.get("password");
        String token = authService.loginAdmin(username, password);
        Admin admin = authService.getAdminByUsername(username);
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("adminId", admin.getId());
        data.put("username", admin.getUsername());
        data.put("name", admin.getRealName() != null ? admin.getRealName() : admin.getUsername());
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
                params.get("address"),
                params.get("description")
        );
        Map<String, Object> data = new HashMap<>();
        data.put("merchantId", merchant.getId());
        data.put("storeName", merchant.getStoreName());
        return Result.success("注册成功", data);
    }

    @NoAuth
    @PostMapping("/merchant/login")
    public Result<Map<String, Object>> merchantLogin(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        String token = authService.loginMerchant(username, password);
        Merchant merchant = authService.getMerchantByUsername(username);
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("merchantId", merchant.getId());
        data.put("id", merchant.getId());
        data.put("username", merchant.getUsername());
        data.put("name", merchant.getStoreName());
        return Result.success("登录成功", data);
    }

    @GetMapping("/merchant/info")
    public Result<Merchant> getMerchantInfo(@RequestParam("merchantId") Long merchantId) {
        return Result.success(authService.getMerchantById(merchantId));
    }

    @NoAuth
    @GetMapping("/merchant/list")
    public Result<List<Merchant>> getMerchantList() {
        return Result.success(authService.getAllMerchants());
    }

    // ==================== 通用 ====================

    @PostMapping("/logout")
    public Result<String> logout(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        authService.logout(token);
        return Result.success("退出成功");
    }
}
