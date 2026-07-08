package com.example.resources.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.resources.dao.ResourceCategoryDao;
import com.example.resources.dao.ResourceItemDao;
import com.example.resources.domain.ResourceCategory;
import com.example.resources.domain.ResourceItem;
import com.example.resources.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ClassName: ResourceServiceImpl
 * Description: 资源导航服务实现
 *
 * @Author cgp
 * @Version 1.0
 */
@Service
public class ResourceServiceImpl implements ResourceService {

    @Autowired
    private ResourceCategoryDao resourceCategoryDao;

    @Autowired
    private ResourceItemDao resourceItemDao;

    @Override
    public List<ResourceCategory> listResources() {
        // 查询所有资源分类，按 sort 升序
        List<ResourceCategory> categories = resourceCategoryDao.selectList(
                new LambdaQueryWrapper<ResourceCategory>().orderByAsc(ResourceCategory::getSort));
        // 为每个分类填充条目
        for (ResourceCategory category : categories) {
            List<ResourceItem> items = resourceItemDao.selectList(
                    new LambdaQueryWrapper<ResourceItem>()
                            .eq(ResourceItem::getCategory_id, category.getId())
                            .orderByAsc(ResourceItem::getSort));
            category.setItems(items);
        }
        return categories;
    }
}
