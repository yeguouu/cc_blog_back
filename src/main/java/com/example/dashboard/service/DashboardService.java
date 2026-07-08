package com.example.dashboard.service;

import com.example.dashboard.domain.DashboardStats;

/**
 * ClassName: DashboardService
 * Description: 仪表盘服务接口
 *
 * @Author cgp
 * @Version 1.0
 */
public interface DashboardService {

    /**
     * 获取仪表盘统计数据
     */
    DashboardStats getStats();
}
