package com.neusoft.community.user.service.impl;

import com.neusoft.community.common.Result;
import com.neusoft.community.common.exception.BusinessException;
import com.neusoft.community.user.entity.UserProfile;
import com.neusoft.community.user.entity.Wallet;
import com.neusoft.community.user.entity.WalletTransaction;
import com.neusoft.community.user.mapper.UserProfileMapper;
import com.neusoft.community.user.mapper.WalletMapper;
import com.neusoft.community.user.mapper.WalletTransactionMapper;
import com.neusoft.community.user.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserProfileMapper userProfileMapper;
    private final WalletMapper walletMapper;
    private final WalletTransactionMapper walletTransactionMapper;
    private final com.neusoft.community.common.feign.AuthFeignClient authFeignClient;

    @Override
    public UserProfile getProfile(Long userId) {
        UserProfile profile = userProfileMapper.selectById(userId);
        if (profile == null) {
            // 如果 profile 不存在，从 auth 服务获取基本信息并创建
            profile = new UserProfile();
            profile.setUserId(userId);
            userProfileMapper.insert(profile);
        }
        return profile;
    }

    @Override
    @Transactional
    public UserProfile updateProfile(Long userId, UserProfile profile) {
        profile.setUserId(userId);
        UserProfile existing = userProfileMapper.selectById(userId);
        if (existing == null) {
            userProfileMapper.insert(profile);
        } else {
            userProfileMapper.updateById(profile);
        }
        return profile;
    }

    @Override
    public Result<?> getWallet(Long userId) {
        Wallet wallet = walletMapper.selectByUserId(userId);
        if (wallet == null) {
            wallet = createWallet(userId);
        }
        return Result.success(wallet);
    }

    @Override
    @Transactional
    public Result<?> recharge(Long userId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("充值金额必须大于0");
        }
        Wallet wallet = walletMapper.selectByUserId(userId);
        if (wallet == null) {
            wallet = createWallet(userId);
        }
        BigDecimal balanceBefore = wallet.getBalance();
        wallet.setBalance(wallet.getBalance().add(amount));
        walletMapper.updateById(wallet);

        // 写入交易记录
        WalletTransaction tx = new WalletTransaction();
        tx.setUserId(userId);
        tx.setType("recharge");
        tx.setAmount(amount);
        tx.setBalanceBefore(balanceBefore);
        tx.setBalanceAfter(wallet.getBalance());
        tx.setRemark("钱包充值");
        walletTransactionMapper.insert(tx);

        Map<String, Object> data = new HashMap<>();
        data.put("balance", wallet.getBalance());
        return Result.success("充值成功", data);
    }

    @Override
    @Transactional
    public Result<?> deduct(Long userId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("扣款金额必须大于0");
        }
        Wallet wallet = walletMapper.selectByUserId(userId);
        if (wallet == null) {
            throw new BusinessException("钱包不存在，请先充值");
        }
        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new BusinessException("余额不足，当前余额：" + wallet.getBalance() + " 元");
        }
        BigDecimal balanceBefore = wallet.getBalance();
        wallet.setBalance(wallet.getBalance().subtract(amount));
        walletMapper.updateById(wallet);

        // 写入交易记录
        WalletTransaction tx = new WalletTransaction();
        tx.setUserId(userId);
        tx.setType("deduct");
        tx.setAmount(amount);
        tx.setBalanceBefore(balanceBefore);
        tx.setBalanceAfter(wallet.getBalance());
        tx.setRemark("物业缴费扣款");
        walletTransactionMapper.insert(tx);

        Map<String, Object> data = new HashMap<>();
        data.put("balance", wallet.getBalance());
        return Result.success("扣款成功", data);
    }

    @Override
    public List<WalletTransaction> getTransactions(Long userId) {
        return walletTransactionMapper.selectByUserId(userId);
    }

    private Wallet createWallet(Long userId) {
        Wallet wallet = new Wallet();
        wallet.setUserId(userId);
        wallet.setBalance(BigDecimal.ZERO);
        wallet.setFrozenBalance(BigDecimal.ZERO);
        walletMapper.insert(wallet);
        return wallet;
    }
}
