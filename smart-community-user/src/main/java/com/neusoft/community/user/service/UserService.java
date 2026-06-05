package com.neusoft.community.user.service;

import com.neusoft.community.common.Result;
import com.neusoft.community.user.entity.UserProfile;
import com.neusoft.community.user.entity.WalletTransaction;
import java.math.BigDecimal;
import java.util.List;

public interface UserService {
    UserProfile getProfile(Long userId);
    UserProfile updateProfile(Long userId, UserProfile profile);
    Result<?> getWallet(Long userId);
    Result<?> recharge(Long userId, BigDecimal amount);
    Result<?> deduct(Long userId, BigDecimal amount);
    List<WalletTransaction> getTransactions(Long userId);
}
