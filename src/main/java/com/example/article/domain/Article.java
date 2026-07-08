package com.example.article.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * ClassName: Article
 * Description: 文章实体，对应 article 表
 *
 * @Author cgp
 * @Version 1.0
 */
@Data
@TableName("article")
@Accessors(chain = true)
public class Article {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 标题 */
    private String title;

    /** 内容（HTML） */
    private String content;

    /** 摘要 */
    private String summary;

    /** 封面地址 */
    @TableField("cover_url")
    private String cover_url;

    /** 分类ID */
    @TableField("category_id")
    private Long category_id;

    /** 分类名称（非数据库字段，由分类表关联得出） */
    @TableField(exist = false)
    private String category_name;

    /** 状态：1 已发布 / 0 草稿 */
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
