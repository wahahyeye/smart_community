package com.neusoft.community.admin.controller;

import com.neusoft.community.common.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 管理后台仪表盘 - 聚合各服务统计数据（通过 Feign 调用）
 */
@Slf4j
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminDashboardController {

    /**
     * 仪表盘数据 - 实际场景中通过 Feign 聚合各服务统计数据
     */
    @GetMapping("/dashboard")
    public Result<Map<String, Object>> dashboard() {
        Map<String, Object> data = new LinkedHashMap<>();
        // 前端管理首页期望的扁平结构
        data.put("pendingRepairs", 0);
        data.put("pendingComplaints", 0);
        data.put("pendingParkApps", 0);
        data.put("pendingVisitors", 0);
        data.put("totalUsers", 0);
        data.put("totalOrders", 0);
        data.put("totalRevenue", 0);
        data.put("todayVisitors", 0);
        return Result.success(data);
    }

    /**
     * 系统健康检查
     */
    @GetMapping("/health")
    public Result<Map<String, String>> health() {
        Map<String, String> status = new HashMap<>();
        status.put("admin-service", "UP");
        return Result.success(status);
    }
}
