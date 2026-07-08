package com.example.projects.controller;

import com.example.projects.domain.Project;
import com.example.projects.service.ProjectService;
import com.example.utils.response.domain.PageResult;
import com.example.utils.response.domain.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ClassName: ProjectController
 * Description: 项目模块入口，前缀 /projects
 *
 * @Author cgp
 * @Version 1.0
 */
@RestController
@RequestMapping("/projects")
@Slf4j
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    /**
     * 项目列表（分页）
     */
    @GetMapping
    public Result<PageResult<Project>> list(@RequestParam(value = "page", required = false) Long page,
                                            @RequestParam(value = "page_size", required = false) Long pageSize,
                                            @RequestParam(value = "keyword", required = false) String keyword,
                                            @RequestParam(value = "status", required = false) Integer status) {
        return Result.success(projectService.pageProjects(page, pageSize, keyword, status));
    }

    /**
     * 最近项目
     */
    @GetMapping("/recent")
    public Result<List<Project>> recent(@RequestParam(value = "limit", required = false) Integer limit) {
        return Result.success(projectService.getRecent(limit));
    }

    /**
     * 项目详情
     */
    @GetMapping("/{id}")
    public Result<Project> detail(@PathVariable("id") Long id) {
        return Result.success(projectService.getDetail(id));
    }

    /**
     * 创建项目
     */
    @PostMapping
    public Result<Project> create(@RequestBody Project project) {
        return Result.success(projectService.createProject(project));
    }

    /**
     * 更新项目
     */
    @PostMapping("/{id}")
    public Result<Project> update(@PathVariable("id") Long id, @RequestBody Project project) {
        return Result.success(projectService.updateProject(id, project));
    }

    /**
     * 删除项目
     */
    @PostMapping("/{id}/delete")
    public Result<Map<String, Object>> delete(@PathVariable("id") Long id) {
        projectService.deleteProject(id);
        Map<String, Object> data = new HashMap<>();
        data.put("success", true);
        return Result.success(data);
    }
}
