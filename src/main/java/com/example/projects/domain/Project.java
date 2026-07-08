package com.example.projects.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

/**
 * ClassName: Project
 * Description: 项目实体，对应 project 表。tech_stack 以 JSON 存储。
 *
 * @Author cgp
 * @Version 1.0
 */
@Data
@TableName(value = "project", autoResultMap = true)
@Accessors(chain = true)
public class Project {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 标题 */
    private String title;

    /** 描述 */
    private String description;

    /** 封面地址 */
    @TableField("cover_url")
    private String cover_url;

    /** 分类ID */
    @TableField("category_id")
    private Long category_id;

    /** 分类名称（非数据库字段，由分类表关联得出） */
    @TableField(exist = false)
    private String category_name;

    /** 技术栈（JSON 存储） */
    @TableField(value = "tech_stack", typeHandler = JacksonTypeHandler.class)
    private List<String> tech_stack;

    /** GitHub 地址 */
    @TableField("github_url")
    private String github_url;

    /** 演示地址 */
    @TableField("demo_url")
    private String demo_url;

    /** 状态 */
    private Integer status;

    /** 浏览量 */
    @TableField("view_count")
    private Integer view_count;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("created_at")
    private LocalDateTime created_at;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("updated_at")
    private LocalDateTime updated_at;
}
