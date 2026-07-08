package com.example.projects.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.projects.domain.Project;
import com.example.utils.response.domain.PageResult;

import java.util.List;

/**
 * ClassName: ProjectService
 * Description: 项目服务接口
 *
 * @Author cgp
 * @Version 1.0
 */
public interface ProjectService extends IService<Project> {

    /**
     * 分页查询项目列表
     *
     * @param page     页码
     * @param pageSize 每页大小
     * @param keyword  关键词（可空，匹配标题）
     * @param status   状态（可空）
     */
    PageResult<Project> pageProjects(Long page, Long pageSize, String keyword, Integer status);

    /**
     * 项目详情（浏览量+1）
     */
    Project getDetail(Long id);

    /**
     * 最近项目
     */
    List<Project> getRecent(Integer limit);

    /**
     * 创建项目
     */
    Project createProject(Project project);

    /**
     * 更新项目
     */
    Project updateProject(Long id, Project project);

    /**
     * 删除项目
     */
    void deleteProject(Long id);
}
