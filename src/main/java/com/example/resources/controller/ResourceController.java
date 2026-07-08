package com.example.resources.controller;

import com.example.resources.domain.ResourceCategory;
import com.example.resources.service.ResourceService;
import com.example.utils.response.domain.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * ClassName: ResourceController
 * Description: 资源导航模块入口，前缀 /api/resources
 *
 * @Author cgp
 * @Version 1.0
 */
@RestController
@RequestMapping("/api/resources")
@Slf4j
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    /**
     * 资源列表
     */
    @GetMapping
    public Result<List<ResourceCategory>> list() {
        return Result.success(resourceService.listResources());
    }
}
