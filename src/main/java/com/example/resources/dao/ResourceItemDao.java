package com.example.resources.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.resources.domain.ResourceItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * ClassName: ResourceItemDao
 * Description: 资源条目表 Mapper
 *
 * @Author cgp
 * @Version 1.0
 */
@Mapper
public interface ResourceItemDao extends BaseMapper<ResourceItem> {
}
