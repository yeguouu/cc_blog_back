package com.example.category.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.category.domain.Category;

import java.util.List;

/**
 * ClassName: CategoryService
 * Description: 分类服务接口
 *
 * @Author cgp
 * @Version 1.0
 */
public interface CategoryService extends IService<Category> {

    /**
     * 查询分类列表（含文章数量统计）
     */
    List<Category> listCategories();

    /**
     * 分类详情
     */
    Category getDetail(Long id);

    /**
     * 创建分类
     */
    Category createCategory(Category category);

    /**
     * 更新分类
     */
    Category updateCategory(Long id, Category category);

    /**
     * 删除分类
     */
    void deleteCategory(Long id);
}
