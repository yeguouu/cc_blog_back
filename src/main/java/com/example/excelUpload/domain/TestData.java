package com.example.excelUpload.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ClassName: Excel
 * Description:
 *
 * @Author cgp
 * @Email chengp5@xiaopeng.com
 * @Create 2026/1/12 16:18
 * @Version 1.0
 */
@Data
@TableName("d_excel_upload")
@Accessors(chain=true)
public class TestData {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 种类
     */
    private String type;

    /**
     * 描述
     */
    private String good;
}
