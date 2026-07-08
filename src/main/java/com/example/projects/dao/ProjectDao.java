package com.example.projects.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.projects.domain.Project;
import org.apache.ibatis.annotations.Mapper;

/**
 * ClassName: ProjectDao
 * Description: 项目表 Mapper
 *
 * @Author cgp
 * @Version 1.0
 */
@Mapper
public interface ProjectDao extends BaseMapper<Project> {
}
