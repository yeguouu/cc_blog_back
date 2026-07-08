package com.example.article.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.article.domain.Article;
import com.example.utils.response.domain.PageResult;

import java.util.List;

/**
 * ClassName: ArticleService
 * Description: 文章服务接口
 *
 * @Author cgp
 * @Version 1.0
 */
public interface ArticleService extends IService<Article> {

    /**
     * 分页查询文章列表
     *
     * @param page        页码
     * @param pageSize    每页大小
     * @param categoryId  分类ID（可空）
     * @param keyword     关键词（可空，匹配标题）
     */
    PageResult<Article> pageArticles(Long page, Long pageSize, Long categoryId, String keyword);

    /**
     * 文章详情（浏览量+1）
     */
    Article getDetail(Long id);

    /**
     * 最近文章
     */
    List<Article> getRecent(Integer limit);

    /**
     * 相关推荐（同分类下的其它文章）
     */
    List<Article> getRecommend(Long id, Integer limit);

    /**
     * 创建文章
     */
    Article createArticle(Article article);

    /**
     * 更新文章
     */
    Article updateArticle(Long id, Article article);

    /**
     * 删除文章
     */
    void deleteArticle(Long id);
}
