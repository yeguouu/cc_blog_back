package com.example.excelUpload.excel;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.read.listener.ReadListener;
import com.alibaba.excel.util.ListUtils;
import com.example.excelUpload.domain.TestData;
import com.example.excelUpload.domain.TestDataExcel;
import com.example.excelUpload.service.ExcelUploadService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.compress.utils.Lists;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * ClassName: TestDataListener
 * Description:
 *
 * @Author cgp
 * @Email chengp5@xiaopeng.com
 * @Create 2026/1/12 17:56
 * @Version 1.0
 */
@Slf4j
public class TestDataListener implements ReadListener<TestDataExcel> {
    private static final int BATCH_COUNT = 100;


    private List<TestDataExcel> dataList = Lists.newArrayList();


    private ExcelUploadService excelUploadService;

    public TestDataListener(ExcelUploadService excelUploadService) {
        this.excelUploadService = excelUploadService;
    }


    @Override
    public void invoke(TestDataExcel excel, AnalysisContext analysisContext) {
        dataList.add(excel);
        // 达到BATCH_COUNT了，需要去存储一次数据库，防止数据几万条数据在内存，容易OOM
        if (dataList.size() >= BATCH_COUNT) {
            save();
            dataList = ListUtils.newArrayListWithExpectedSize(BATCH_COUNT);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        save();
        log.info("解析完成");
    }

    @Transactional
    public void save() {
        log.info("{}条数据，开始存储数据库！", dataList.size());
        // 将Excel数据转换为实体对象
        List<TestData> list = Lists.newArrayList();
        for (TestDataExcel excelData : dataList) {
            TestData testData = new TestData();
            testData.setType(excelData.getType());
            testData.setGood(excelData.getGood());
            list.add(testData);
        }
        if (!list.isEmpty()) {
            excelUploadService.saveBatch(list);
        }
        log.info("存储数据库完成！");
    }
}
