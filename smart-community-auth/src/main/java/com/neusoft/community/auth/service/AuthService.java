package com.neusoft.community.auth.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neusoft.community.auth.entity.Admin;
import com.neusoft.community.auth.entity.Merchant;
import com.neusoft.community.auth.entity.User;

/**
 * 认证服务接口
 */
public interface AuthService {

    // ========== 用户相关 ==========
    User registerUser(String username, String password, String phone, String email);
    String loginUser(String username, String password);
    User getUserById(Long userId);
    User getUserByUsername(String username);
    User updateUser(Long userId, User data);

    // ========== 管理员相关 ==========
    String loginAdmin(String username, String password);
    Admin getAdminById(Long adminId);
    Admin getAdminByUsername(String username);

    // ========== 商家相关 ==========
    Merchant registerMerchant(String storeName, String username, String password, String phone, String address, String description);
    String loginMerchant(String username, String password);
    Merchant getMerchantById(Long merchantId);
    Merchant getMerchantByUsername(String username);
    List<Merchant> getAllMerchants();

    // ========== 通用 ==========
    void logout(String token);
    void changePassword(Long userId, String oldPassword, String newPassword, String role);
}
