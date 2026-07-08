package com.example.article.controller;

import com.example.article.domain.Article;
import com.example.article.service.ArticleService;
import com.example.utils.response.domain.PageResult;
import com.example.utils.response.domain.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ClassName: ArticleController
 * Description: 文章模块入口，前缀 /api/articles
 *
 * @Author cgp
 * @Version 1.0
 */
@RestController
@RequestMapping("/api/articles")
@Slf4j
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    /**
     * 文章列表（分页）
     */
    @GetMapping
    public Result<PageResult<Article>> list(@RequestParam(value = "page", required = false) Long page,
                                            @RequestParam(value = "page_size", required = false) Long pageSize,
                                            @RequestParam(value = "category_id", required = false) Long categoryId,
                                            @RequestParam(value = "keyword", required = false) String keyword) {
        return Result.success(articleService.pageArticles(page, pageSize, categoryId, keyword));
    }

    /**
     * 最近文章
     */
    @GetMapping("/recent")
    public Result<List<Article>> recent(@RequestParam(value = "limit", required = false) Integer limit) {
        return Result.success(articleService.getRecent(limit));
    }

    /**
     * 文章详情
     */
    @GetMapping("/{id}")
    public Result<Article> detail(@PathVariable("id") Long id) {
        return Result.success(articleService.getDetail(id));
    }

    /**
     * 相关推荐
     */
    @GetMapping("/{id}/recommend")
    public Result<List<Article>> recommend(@PathVariable("id") Long id,
                                           @RequestParam(value = "limit", required = false) Integer limit) {
        return Result.success(articleService.getRecommend(id, limit));
    }

    /**
     * 创建文章
     */
    @PostMapping
    public Result<Article> create(@RequestBody Article article) {
        return Result.success(articleService.createArticle(article));
    }

    /**
     * 更新文章
     */
    @PostMapping("/{id}")
    public Result<Article> update(@PathVariable("id") Long id, @RequestBody Article article) {
        return Result.success(articleService.updateArticle(id, article));
    }

    /**
     * 删除文章
     */
    @PostMapping("/{id}/delete")
    public Result<Map<String, Object>> delete(@PathVariable("id") Long id) {
        articleService.deleteArticle(id);
        Map<String, Object> data = new HashMap<>();
        data.put("success", true);
        return Result.success(data);
    }
}
