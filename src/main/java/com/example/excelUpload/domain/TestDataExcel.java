package com.example.excelUpload.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * ClassName: TestModelExcel
 * Description:
 *
 * @Author cgp
 * @Email chengp5@xiaopeng.com
 * @Create 2026/1/12 17:49
 * @Version 1.0
 */
@Data
public class TestDataExcel {

    @ExcelProperty(value = "种类")
    private String type;

    @ExcelProperty(value = "描述")
    private String good;
}
