package com.example.excelUpload.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.excelUpload.domain.TestData;
import org.apache.ibatis.annotations.Mapper;

/**
 * ClassName: ExcelDao
 * Description:
 *
 * @Author cgp
 * @Email chengp5@xiaopeng.com
 * @Create 2026/1/12 16:30
 * @Version 1.0
 */
@Mapper
public interface ExcelDao extends BaseMapper<TestData> {
}
