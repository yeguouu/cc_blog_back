package com.example.resources.service;

import com.example.resources.domain.ResourceCategory;

import java.util.List;

/**
 * ClassName: ResourceService
 * Description: 资源导航服务接口
 *
 * @Author cgp
 * @Version 1.0
 */
public interface ResourceService {

    /**
     * 查询资源列表（分类 + 条目）
     */
    List<ResourceCategory> listResources();
}
