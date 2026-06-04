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
        data.put("title", "智慧社区管理后台");
        data.put("version", "2.0.0");

        // 待处理事项统计（需要通过 Feign 调用各服务获取）
        Map<String, Object> pendingStats = new HashMap<>();
        pendingStats.put("pendingRepairs", 0);
        pendingStats.put("pendingComplaints", 0);
        pendingStats.put("pendingParkApps", 0);
        pendingStats.put("pendingVisitors", 0);
        data.put("pendingStats", pendingStats);

        // 概览数据
        Map<String, Object> overview = new HashMap<>();
        overview.put("totalUsers", 0);
        overview.put("totalOrders", 0);
        overview.put("totalRevenue", 0);
        overview.put("todayVisitors", 0);
        data.put("overview", overview);

        // 最近公告
        data.put("recentNotices", new Object[]{});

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
