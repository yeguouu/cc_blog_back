package com.example.lives.controller;

import com.example.lives.domain.LifeRecord;
import com.example.lives.service.LifeRecordService;
import com.example.utils.response.domain.PageResult;
import com.example.utils.response.domain.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ClassName: LifeRecordController
 * Description: 生活记录模块入口，前缀 /api/lives
 *
 * @Author cgp
 * @Version 1.0
 */
@RestController
@RequestMapping("/api/lives")
@Slf4j
public class LifeRecordController {

    @Autowired
    private LifeRecordService lifeRecordService;

    /**
     * 生活记录列表（分页）
     */
    @GetMapping
    public Result<PageResult<LifeRecord>> list(@RequestParam(value = "page", required = false) Long page,
                                               @RequestParam(value = "page_size", required = false) Long pageSize,
                                               @RequestParam(value = "year", required = false) Integer year,
                                               @RequestParam(value = "tag", required = false) String tag) {
        return Result.success(lifeRecordService.pageLives(page, pageSize, year, tag));
    }

    /**
     * 最近生活记录
     */
    @GetMapping("/recent")
    public Result<List<LifeRecord>> recent(@RequestParam(value = "limit", required = false) Integer limit) {
        return Result.success(lifeRecordService.getRecent(limit));
    }

    /**
     * 生活记录详情
     */
    @GetMapping("/{id}")
    public Result<LifeRecord> detail(@PathVariable("id") Long id) {
        return Result.success(lifeRecordService.getDetail(id));
    }
}
