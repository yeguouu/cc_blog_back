package com.example.dashboard.service.impl;

import com.example.article.dao.ArticleDao;
import com.example.article.domain.Article;
import com.example.category.dao.CategoryDao;
import com.example.dashboard.domain.DashboardStats;
import com.example.dashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ClassName: DashboardServiceImpl
 * Description: 仪表盘服务实现，聚合文章/分类/浏览量等统计
 *
 * @Author cgp
 * @Version 1.0
 */
@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private ArticleDao articleDao;

    @Autowired
    private CategoryDao categoryDao;

    @Override
    public DashboardStats getStats() {
        DashboardStats stats = new DashboardStats();
        // 文章总数
        stats.setArticleCount(articleDao.selectCount(null));
        // 分类总数
        stats.setCategoryCount(categoryDao.selectCount(null));
        // 浏览总量：累加所有文章的浏览量
        long viewTotal = 0L;
        List<Article> articles = articleDao.selectList(null);
        for (Article article : articles) {
            if (article.getView_count() != null) {
                viewTotal += article.getView_count();
            }
        }
        stats.setViewCount(viewTotal);
        // 评论总数：暂无评论模块，返回 0
        stats.setCommentCount(0L);
        return stats;
    }
}
