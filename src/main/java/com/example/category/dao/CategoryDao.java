package com.example.category.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.category.domain.Category;
import org.apache.ibatis.annotations.Mapper;

/**
 * ClassName: CategoryDao
 * Description: 分类表 Mapper
 *
 * @Author cgp
 * @Version 1.0
 */
@Mapper
public interface CategoryDao extends BaseMapper<Category> {
}
