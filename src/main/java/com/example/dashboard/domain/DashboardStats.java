package com.example.dashboard.domain;

import lombok.Data;

/**
 * ClassName: DashboardStats
 * Description: 仪表盘统计数据返回结构
 *
 * @Author cgp
 * @Version 1.0
 */
@Data
public class DashboardStats {
    /** 文章总数 */
    private Long articleCount;
    /** 分类总数 */
    private Long categoryCount;
    /** 浏览总量 */
    private Long viewCount;
    /** 评论总数 */
    private Long commentCount;
}
