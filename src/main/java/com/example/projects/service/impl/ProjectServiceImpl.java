package com.example.projects.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.category.dao.CategoryDao;
import com.example.category.domain.Category;
import com.example.projects.dao.ProjectDao;
import com.example.projects.domain.Project;
import com.example.projects.service.ProjectService;
import com.example.utils.response.domain.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

/**
 * ClassName: ProjectServiceImpl
 * Description: 项目服务实现
 *
 * @Author cgp
 * @Version 1.0
 */
@Service
public class ProjectServiceImpl extends ServiceImpl<ProjectDao, Project> implements ProjectService {

    @Autowired
    private CategoryDao categoryDao;

    /**
     * 为项目填充分类名称
     */
    private void fillCategoryName(Project project) {
        if (project != null && project.getCategory_id() != null) {
            Category category = categoryDao.selectById(project.getCategory_id());
            if (category != null) {
                project.setCategory_name(category.getName());
            }
        }
    }

    /**
     * 批量填充分类名称
     */
    private void fillCategoryName(List<Project> projects) {
        if (projects != null) {
            for (Project project : projects) {
                fillCategoryName(project);
            }
        }
    }

    @Override
    public PageResult<Project> pageProjects(Long page, Long pageSize, String keyword, Integer status) {
        long current = page == null ? 1L : page;
        long size = pageSize == null ? 10L : pageSize;
        LambdaQueryWrapper<Project> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Project::getTitle, keyword);
        }
        if (status != null) {
            wrapper.eq(Project::getStatus, status);
        }
        wrapper.orderByDesc(Project::getCreated_at);
        Page<Project> result = this.page(new Page<>(current, size), wrapper);
        fillCategoryName(result.getRecords());
        return new PageResult<>(result.getRecords(), result.getTotal(), current, size);
    }

    @Override
    public Project getDetail(Long id) {
        Project project = this.getById(id);
        if (project == null) {
            throw new RuntimeException("项目不存在");
        }
        // 浏览量 +1
        int views = project.getView_count() == null ? 0 : project.getView_count();
        project.setView_count(views + 1);
        this.updateById(project);
        fillCategoryName(project);
        return project;
    }

    @Override
    public List<Project> getRecent(Integer limit) {
        int size = limit == null ? 5 : limit;
        List<Project> list = this.list(new LambdaQueryWrapper<Project>()
                .orderByDesc(Project::getCreated_at)
                .last("limit " + size));
        fillCategoryName(list);
        return list;
    }

    @Override
    public Project createProject(Project project) {
        LocalDateTime now = LocalDateTime.now();
        project.setCreated_at(now);
        project.setUpdated_at(now);
        if (project.getView_count() == null) {
            project.setView_count(0);
        }
        if (project.getStatus() == null) {
            project.setStatus(0);
        }
        this.save(project);
        fillCategoryName(project);
        return project;
    }

    @Override
    public Project updateProject(Long id, Project project) {
        Project exist = this.getById(id);
        if (exist == null) {
            throw new RuntimeException("项目不存在");
        }
        project.setId(id);
        project.setUpdated_at(LocalDateTime.now());
        this.updateById(project);
        Project updated = this.getById(id);
        fillCategoryName(updated);
        return updated;
    }

    @Override
    public void deleteProject(Long id) {
        this.removeById(id);
    }
}
