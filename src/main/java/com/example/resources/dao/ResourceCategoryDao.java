package com.example.resources.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.resources.domain.ResourceCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * ClassName: ResourceCategoryDao
 * Description: 资源分类表 Mapper
 *
 * @Author cgp
 * @Version 1.0
 */
@Mapper
public interface ResourceCategoryDao extends BaseMapper<ResourceCategory> {
}
