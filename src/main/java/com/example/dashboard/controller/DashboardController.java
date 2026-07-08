package com.example.dashboard.controller;

import com.example.dashboard.domain.DashboardStats;
import com.example.dashboard.service.DashboardService;
import com.example.utils.response.domain.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * ClassName: DashboardController
 * Description: 仪表盘模块入口，前缀 /api/admin/dashboard
 *
 * @Author cgp
 * @Version 1.0
 */
@RestController
@RequestMapping("/api/admin/dashboard")
@Slf4j
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    /**
     * 统计数据
     */
    @GetMapping("/stats")
    public Result<DashboardStats> stats() {
        return Result.success(dashboardService.getStats());
    }
}
