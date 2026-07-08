package com.example.category.controller;

import com.example.category.domain.Category;
import com.example.category.service.CategoryService;
import com.example.utils.response.domain.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ClassName: CategoryController
 * Description: 分类模块入口，前缀 /api/categories
 *
 * @Author cgp
 * @Version 1.0
 */
@RestController
@RequestMapping("/api/categories")
@Slf4j
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * 分类列表
     */
    @GetMapping
    public Result<List<Category>> list() {
        return Result.success(categoryService.listCategories());
    }

    /**
     * 分类详情
     */
    @GetMapping("/{id}")
    public Result<Category> detail(@PathVariable("id") Long id) {
        return Result.success(categoryService.getDetail(id));
    }

    /**
     * 创建分类
     */
    @PostMapping
    public Result<Category> create(@RequestBody Category category) {
        return Result.success(categoryService.createCategory(category));
    }

    /**
     * 更新分类
     */
    @PostMapping("/{id}")
    public Result<Category> update(@PathVariable("id") Long id, @RequestBody Category category) {
        return Result.success(categoryService.updateCategory(id, category));
    }

    /**
     * 删除分类
     */
    @PostMapping("/{id}/delete")
    public Result<Map<String, Object>> delete(@PathVariable("id") Long id) {
        categoryService.deleteCategory(id);
        Map<String, Object> data = new HashMap<>();
        data.put("success", true);
        return Result.success(data);
    }
}
