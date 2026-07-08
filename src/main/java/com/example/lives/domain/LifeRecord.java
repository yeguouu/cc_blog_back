package com.example.lives.domain;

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
 * ClassName: LifeRecord
 * Description: 生活记录实体，对应 life_record 表。
 *              images/tags 以 JSON 字符串形式存储在单列中。
 *
 * @Author cgp
 * @Version 1.0
 */
@Data
@TableName(value = "life_record", autoResultMap = true)
@Accessors(chain = true)
public class LifeRecord {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 内容 */
    private String content;

    /** 日期（字符串形式，如 2026-07-08） */
    private String date;

    /** 图片列表（JSON 存储） */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> images;

    /** 标签列表（JSON 存储） */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> tags;

    /** 年份 */
    private Integer year;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("created_at")
    private LocalDateTime created_at;
}
