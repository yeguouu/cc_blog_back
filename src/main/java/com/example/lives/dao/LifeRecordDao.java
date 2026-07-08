package com.example.lives.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.lives.domain.LifeRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * ClassName: LifeRecordDao
 * Description: 生活记录表 Mapper
 *
 * @Author cgp
 * @Version 1.0
 */
@Mapper
public interface LifeRecordDao extends BaseMapper<LifeRecord> {
}
