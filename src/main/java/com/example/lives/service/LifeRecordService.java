package com.example.lives.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.lives.domain.LifeRecord;
import com.example.utils.response.domain.PageResult;

import java.util.List;

/**
 * ClassName: LifeRecordService
 * Description: 生活记录服务接口
 *
 * @Author cgp
 * @Version 1.0
 */
public interface LifeRecordService extends IService<LifeRecord> {

    /**
     * 分页查询生活记录
     *
     * @param page     页码
     * @param pageSize 每页大小
     * @param year     年份（可空）
     * @param tag      标签（可空）
     */
    PageResult<LifeRecord> pageLives(Long page, Long pageSize, Integer year, String tag);

    /**
     * 最近生活记录
     */
    List<LifeRecord> getRecent(Integer limit);

    /**
     * 生活记录详情
     */
    LifeRecord getDetail(Long id);
}
