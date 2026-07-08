package com.example.excelUpload.service.impl;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.excelUpload.dao.ExcelDao;
import com.example.excelUpload.domain.TestData;
import com.example.excelUpload.domain.TestDataExcel;
import com.example.excelUpload.excel.TestDataListener;
import com.example.excelUpload.service.ExcelUploadService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * ClassName: ExcelUploadServiceImpl
 * Description:
 *
 * @Author cgp
 * @Email chengp5@xiaopeng.com
 * @Create 2026/1/12 16:20
 * @Version 1.0
 */
@Service
public class ExcelUploadServiceImpl extends ServiceImpl<ExcelDao, TestData> implements ExcelUploadService{
    @Override
    public boolean uploadExcel(MultipartFile file) {
        // 先清空表中所有数据
        this.remove(new LambdaQueryWrapper<>());
        try {
            EasyExcel.read(file.getInputStream(),
                            TestDataExcel.class,
                            new TestDataListener(this))
                    .sheet()
                    .doRead();
            return true;
        } catch (IOException e) {
            throw new Error("上传失败");
        }
    }
}
