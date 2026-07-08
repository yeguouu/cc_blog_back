package com.example.resources.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ClassName: ResourceItem
 * Description: 资源条目实体，对应 resource_item 表
 *
 * @Author cgp
 * @Version 1.0
 */
@Data
@TableName("resource_item")
@Accessors(chain = true)
public class ResourceItem {

    /** 主键ID（不返回给前端） */
    @TableId(type = IdType.AUTO)
    @JsonIgnore
    private Long id;

    /** 所属资源分类ID（不返回给前端） */
    @TableField("category_id")
    @JsonIgnore
    private Long category_id;

    /** 名称 */
    private String name;

    /** 描述 */
    private String description;

    /** 链接地址 */
    private String url;

    /** 标签 */
    private String tag;

    /** 排序（不返回给前端） */
    @JsonIgnore
    private Integer sort;
}
