package com.example.excelUpload.controller;

import com.example.excelUpload.service.ExcelUploadService;
import com.example.utils.response.domain.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * ClassName: ExcelUpload
 * Description:
 *
 * @Author cgp
 * @Email chengp5@xiaopeng.com
 * @Create 2026/1/12 15:47
 * @Version 1.0
 */
@RestController
@RequestMapping("/api")
@Slf4j
public class ExcelUploadController {
    @Autowired
    private ExcelUploadService excelUploadService;

    /**
     * 模板Excel文件上传
     */
    @PostMapping("/excel/upload")
    public Result uploadExcel(@RequestParam("file") MultipartFile file) {
        boolean b = excelUploadService.uploadExcel(file);
        return Result.success(b);
    }
}
