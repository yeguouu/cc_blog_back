package com.example.auth.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.auth.domain.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * ClassName: UserDao
 * Description: 用户表 Mapper
 *
 * @Author cgp
 * @Version 1.0
 */
@Mapper
public interface UserDao extends BaseMapper<User> {
}
