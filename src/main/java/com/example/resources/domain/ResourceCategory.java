package com.example.resources.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * ClassName: ResourceCategory
 * Description: 资源分类实体，对应 resource_category 表，内含资源条目列表
 *
 * @Author cgp
 * @Version 1.0
 */
@Data
@TableName("resource_category")
@Accessors(chain = true)
public class ResourceCategory {

    /** 主键ID（不返回给前端，前端只关心 title/icon/items） */
    @TableId(type = IdType.AUTO)
    @JsonIgnore
    private Long id;

    /** 分类标题 */
    private String title;

    /** 图标 */
    private String icon;

    /** 排序（不返回给前端） */
    @JsonIgnore
    private Integer sort;

    /** 该分类下的资源条目（非数据库字段，关联查询得出） */
    @TableField(exist = false)
    private List<ResourceItem> items;
}
