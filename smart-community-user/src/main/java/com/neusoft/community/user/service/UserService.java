package com.neusoft.community.user.service;

import com.neusoft.community.common.Result;
import com.neusoft.community.user.entity.UserProfile;
import java.math.BigDecimal;

public interface UserService {
    UserProfile getProfile(Long userId);
    UserProfile updateProfile(Long userId, UserProfile profile);
    Result<?> getWallet(Long userId);
    Result<?> recharge(Long userId, BigDecimal amount);
}
