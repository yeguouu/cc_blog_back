package com.example.category.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ClassName: Category
 * Description: 分类实体，对应 category 表
 *
 * @Author cgp
 * @Version 1.0
 */
@Data
@TableName("category")
@Accessors(chain = true)
public class Category {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 分类名称 */
    private String name;

    /** 分类描述 */
    private String description;

    /** 该分类下文章数量（非数据库字段，由文章表统计得出） */
    @TableField(exist = false)
    private Long articleCount;
}
