package com.example.category.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.article.dao.ArticleDao;
import com.example.article.domain.Article;
import com.example.category.dao.CategoryDao;
import com.example.category.domain.Category;
import com.example.category.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ClassName: CategoryServiceImpl
 * Description: 分类服务实现
 *
 * @Author cgp
 * @Version 1.0
 */
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryDao, Category> implements CategoryService {

    @Autowired
    private ArticleDao articleDao;

    /**
     * 统计指定分类下的文章数量
     */
    private Long countArticles(Long categoryId) {
        return articleDao.selectCount(new LambdaQueryWrapper<Article>()
                .eq(Article::getCategory_id, categoryId));
    }

    @Override
    public List<Category> listCategories() {
        List<Category> categories = this.list();
        // 为每个分类补充文章数量
        for (Category category : categories) {
            category.setArticleCount(countArticles(category.getId()));
        }
        return categories;
    }

    @Override
    public Category getDetail(Long id) {
        Category category = this.getById(id);
        if (category == null) {
            throw new RuntimeException("分类不存在");
        }
        category.setArticleCount(countArticles(id));
        return category;
    }

    @Override
    public Category createCategory(Category category) {
        this.save(category);
        category.setArticleCount(0L);
        return category;
    }

    @Override
    public Category updateCategory(Long id, Category category) {
        Category exist = this.getById(id);
        if (exist == null) {
            throw new RuntimeException("分类不存在");
        }
        category.setId(id);
        this.updateById(category);
        return getDetail(id);
    }

    @Override
    public void deleteCategory(Long id) {
        this.removeById(id);
    }
}
