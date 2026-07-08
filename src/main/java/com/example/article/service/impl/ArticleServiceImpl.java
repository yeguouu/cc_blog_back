package com.example.article.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.article.dao.ArticleDao;
import com.example.article.domain.Article;
import com.example.article.service.ArticleService;
import com.example.category.dao.CategoryDao;
import com.example.category.domain.Category;
import com.example.utils.response.domain.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

/**
 * ClassName: ArticleServiceImpl
 * Description: 文章服务实现
 *
 * @Author cgp
 * @Version 1.0
 */
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleDao, Article> implements ArticleService {

    @Autowired
    private CategoryDao categoryDao;

    /**
     * 为文章填充分类名称
     */
    private void fillCategoryName(Article article) {
        if (article != null && article.getCategory_id() != null) {
            Category category = categoryDao.selectById(article.getCategory_id());
            if (category != null) {
                article.setCategory_name(category.getName());
            }
        }
    }

    /**
     * 批量填充分类名称
     */
    private void fillCategoryName(List<Article> articles) {
        if (articles != null) {
            for (Article article : articles) {
                fillCategoryName(article);
            }
        }
    }

    @Override
    public PageResult<Article> pageArticles(Long page, Long pageSize, Long categoryId, String keyword) {
        long current = page == null ? 1L : page;
        long size = pageSize == null ? 10L : pageSize;
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
        if (categoryId != null) {
            wrapper.eq(Article::getCategory_id, categoryId);
        }
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Article::getTitle, keyword);
        }
        wrapper.orderByDesc(Article::getCreated_at);
        Page<Article> result = this.page(new Page<>(current, size), wrapper);
        fillCategoryName(result.getRecords());
        return new PageResult<>(result.getRecords(), result.getTotal(), current, size);
    }

    @Override
    public Article getDetail(Long id) {
        Article article = this.getById(id);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        // 浏览量 +1
        int views = article.getView_count() == null ? 0 : article.getView_count();
        article.setView_count(views + 1);
        this.updateById(article);
        fillCategoryName(article);
        return article;
    }

    @Override
    public List<Article> getRecent(Integer limit) {
        int size = limit == null ? 5 : limit;
        List<Article> list = this.list(new LambdaQueryWrapper<Article>()
                .orderByDesc(Article::getCreated_at)
                .last("limit " + size));
        fillCategoryName(list);
        return list;
    }

    @Override
    public List<Article> getRecommend(Long id, Integer limit) {
        int size = limit == null ? 5 : limit;
        Article current = this.getById(id);
        if (current == null) {
            throw new RuntimeException("文章不存在");
        }
        // 同分类下的其它文章
        List<Article> list = this.list(new LambdaQueryWrapper<Article>()
                .eq(current.getCategory_id() != null, Article::getCategory_id, current.getCategory_id())
                .ne(Article::getId, id)
                .orderByDesc(Article::getCreated_at)
                .last("limit " + size));
        fillCategoryName(list);
        return list;
    }

    @Override
    public Article createArticle(Article article) {
        LocalDateTime now = LocalDateTime.now();
        article.setCreated_at(now);
        article.setUpdated_at(now);
        if (article.getView_count() == null) {
            article.setView_count(0);
        }
        if (article.getStatus() == null) {
            article.setStatus(0);
        }
        this.save(article);
        fillCategoryName(article);
        return article;
    }

    @Override
    public Article updateArticle(Long id, Article article) {
        Article exist = this.getById(id);
        if (exist == null) {
            throw new RuntimeException("文章不存在");
        }
        article.setId(id);
        article.setUpdated_at(LocalDateTime.now());
        this.updateById(article);
        Article updated = this.getById(id);
        fillCategoryName(updated);
        return updated;
    }

    @Override
    public void deleteArticle(Long id) {
        this.removeById(id);
    }
}
