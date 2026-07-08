package com.example.excelUpload.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.excelUpload.domain.TestData;
import org.springframework.web.multipart.MultipartFile;

/**
 * ClassName: ExcelUpload
 * Description:
 *
 * @Author cgp
 * @Email chengp5@xiaopeng.com
 * @Create 2026/1/12 16:13
 * @Version 1.0
 */
public interface ExcelUploadService extends IService<TestData> {
    boolean uploadExcel(MultipartFile file);
}
