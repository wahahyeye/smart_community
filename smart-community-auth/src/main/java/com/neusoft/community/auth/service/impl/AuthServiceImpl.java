package com.neusoft.community.auth.service.impl;

import com.neusoft.community.auth.entity.Admin;
import com.neusoft.community.auth.entity.Merchant;
import com.neusoft.community.auth.entity.User;
import com.neusoft.community.auth.mapper.AdminMapper;
import com.neusoft.community.auth.mapper.MerchantMapper;
import com.neusoft.community.auth.mapper.UserMapper;
import com.neusoft.community.auth.service.AuthService;
import com.neusoft.community.common.exception.BusinessException;
import com.neusoft.community.common.util.JwtUtil;
import com.neusoft.community.common.util.TokenService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;
    private final AdminMapper adminMapper;
    private final MerchantMapper merchantMapper;
    private final TokenService tokenService;
    private final JwtUtil jwtUtil;

    // ==================== 用户 ====================

    @Override
    @Transactional
    public User registerUser(String username, String password, String phone, String email) {
        User existUser = userMapper.selectByUsername(username);
        if (existUser != null) {
            throw new BusinessException("用户名已存在");
        }
        if (userMapper.selectByPhone(phone) != null) {
            throw new BusinessException("手机号已被注册");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));
        user.setPhone(phone);
        user.setEmail(email);
        user.setStatus(1);
        userMapper.insert(user);
        return user;
    }

    @Override
    public String loginUser(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if (user.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }
        if (!BCrypt.checkpw(password, user.getPassword())) {
            throw new BusinessException("密码错误");
        }

        // 生成 Redis Token 和 JWT
        String redisToken = tokenService.generateTokenForUser(user.getId());
        // 同时返回 JWT（携带 userId 和 role，方便网关和服务间传递）
        String jwt = jwtUtil.generateToken(user.getId(), "USER");
        // 返回 Redis Token（前端使用），JWT 可在 gateway 层生成
        log.info("用户 {} 登录成功", username);
        return redisToken;
    }

    @Override
    public User getUserById(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        return user;
    }

    @Override
    public User getUserByUsername(String username) {
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        return user;
    }

    @Override
    @Transactional
    public User updateUser(Long userId, User data) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if (data.getUsername() != null && !data.getUsername().isEmpty()) {
            user.setUsername(data.getUsername());
        }
        if (data.getEmail() != null) {
            user.setEmail(data.getEmail());
        }
        if (data.getPhone() != null) {
            user.setPhone(data.getPhone());
        }
        if (data.getAvatar() != null) {
            user.setAvatar(data.getAvatar());
        }
        if (data.getRealName() != null) {
            user.setRealName(data.getRealName());
        }
        userMapper.updateById(user);
        return user;
    }

    // ==================== 管理员 ====================

    @Override
    public String loginAdmin(String username, String password) {
        Admin admin = adminMapper.selectByUsername(username);
        if (admin == null) {
            throw new BusinessException("管理员不存在");
        }
        if (admin.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }
        if (!password.equals(admin.getPassword())) {
            throw new BusinessException("密码错误");
        }
        String token = tokenService.generateTokenForAdmin(admin.getId());
        log.info("管理员 {} 登录成功", username);
        return token;
    }

    @Override
    public Admin getAdminById(Long adminId) {
        Admin admin = adminMapper.selectById(adminId);
        if (admin == null) {
            throw new BusinessException("管理员不存在");
        }
        return admin;
    }

    @Override
    public Admin getAdminByUsername(String username) {
        Admin admin = adminMapper.selectByUsername(username);
        if (admin == null) {
            throw new BusinessException("管理员不存在");
        }
        return admin;
    }

    // ==================== 商家 ====================

    @Override
    @Transactional
    public Merchant registerMerchant(String storeName, String username, String password, String phone, String address, String description) {
        Merchant exist = merchantMapper.selectByUsername(username);
        if (exist != null) {
            throw new BusinessException("商家用户名已存在");
        }

        Merchant merchant = new Merchant();
        merchant.setStoreName(storeName);
        merchant.setUsername(username);
        merchant.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));
        merchant.setPhone(phone);
        merchant.setAddress(address);
        merchant.setDescription(description);
        merchant.setStatus(1);
        merchantMapper.insert(merchant);
        return merchant;
    }

    @Override
    public String loginMerchant(String username, String password) {
        Merchant merchant = merchantMapper.selectByUsername(username);
        if (merchant == null) {
            throw new BusinessException("商家不存在");
        }
        if (merchant.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }
        if (!BCrypt.checkpw(password, merchant.getPassword())) {
            throw new BusinessException("密码错误");
        }
        String token = tokenService.generateTokenForMerchant(merchant.getId());
        log.info("商家 {} 登录成功", username);
        return token;
    }

    @Override
    public Merchant getMerchantById(Long merchantId) {
        Merchant merchant = merchantMapper.selectById(merchantId);
        if (merchant == null) {
            throw new BusinessException("商家不存在");
        }
        return merchant;
    }

    @Override
    public Merchant getMerchantByUsername(String username) {
        Merchant merchant = merchantMapper.selectByUsername(username);
        if (merchant == null) {
            throw new BusinessException("商家不存在");
        }
        return merchant;
    }

    // ==================== 通用 ====================

    @Override
    public void logout(String token) {
        tokenService.invalidateToken(token);
    }

    @Override
    @Transactional
    public void changePassword(Long userId, String oldPassword, String newPassword, String role) {
        if ("ADMIN".equals(role)) {
            Admin admin = adminMapper.selectById(userId);
            if (!oldPassword.equals(admin.getPassword())) {
                throw new BusinessException("原密码错误");
            }
            admin.setPassword(newPassword);
            adminMapper.updateById(admin);
        } else if ("MERCHANT".equals(role)) {
            Merchant merchant = merchantMapper.selectById(userId);
            if (!BCrypt.checkpw(oldPassword, merchant.getPassword())) {
                throw new BusinessException("原密码错误");
            }
            merchant.setPassword(BCrypt.hashpw(newPassword, BCrypt.gensalt()));
            merchantMapper.updateById(merchant);
        } else {
            User user = userMapper.selectById(userId);
            if (!BCrypt.checkpw(oldPassword, user.getPassword())) {
                throw new BusinessException("原密码错误");
            }
            user.setPassword(BCrypt.hashpw(newPassword, BCrypt.gensalt()));
            userMapper.updateById(user);
        }
    }
}
