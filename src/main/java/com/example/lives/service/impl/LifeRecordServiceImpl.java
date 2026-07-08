package com.example.lives.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.lives.dao.LifeRecordDao;
import com.example.lives.domain.LifeRecord;
import com.example.lives.service.LifeRecordService;
import com.example.utils.response.domain.PageResult;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * ClassName: LifeRecordServiceImpl
 * Description: 生活记录服务实现
 *
 * @Author cgp
 * @Version 1.0
 */
@Service
public class LifeRecordServiceImpl extends ServiceImpl<LifeRecordDao, LifeRecord> implements LifeRecordService {

    @Override
    public PageResult<LifeRecord> pageLives(Long page, Long pageSize, Integer year, String tag) {
        long current = page == null ? 1L : page;
        long size = pageSize == null ? 10L : pageSize;
        LambdaQueryWrapper<LifeRecord> wrapper = new LambdaQueryWrapper<>();
        if (year != null) {
            wrapper.eq(LifeRecord::getYear, year);
        }
        if (StringUtils.hasText(tag)) {
            // tags 以 JSON 字符串存储，使用模糊匹配包含该标签
            wrapper.like(LifeRecord::getTags, tag);
        }
        wrapper.orderByDesc(LifeRecord::getCreated_at);
        Page<LifeRecord> result = this.page(new Page<>(current, size), wrapper);
        return new PageResult<>(result.getRecords(), result.getTotal(), current, size);
    }

    @Override
    public List<LifeRecord> getRecent(Integer limit) {
        int size = limit == null ? 5 : limit;
        return this.list(new LambdaQueryWrapper<LifeRecord>()
                .orderByDesc(LifeRecord::getCreated_at)
                .last("limit " + size));
    }

    @Override
    public LifeRecord getDetail(Long id) {
        LifeRecord record = this.getById(id);
        if (record == null) {
            throw new RuntimeException("生活记录不存在");
        }
        return record;
    }
}
