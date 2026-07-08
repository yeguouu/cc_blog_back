package com.example.auth.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.auth.dao.UserDao;
import com.example.auth.domain.User;
import com.example.auth.domain.dto.LoginDTO;
import com.example.auth.domain.vo.AuthVO;
import com.example.auth.service.AuthService;
import com.example.utils.SecurityUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * ClassName: AuthServiceImpl
 * Description: 认证服务实现
 *
 * @Author cgp
 * @Version 1.0
 */
@Service
public class AuthServiceImpl extends ServiceImpl<UserDao, User> implements AuthService {

    @Override
    public AuthVO login(LoginDTO loginDTO) {
        if (loginDTO == null || loginDTO.getUsername() == null || loginDTO.getPassword() == null) {
            throw new RuntimeException("用户名或密码不能为空");
        }
        // 根据用户名查询用户
        User user = this.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, loginDTO.getUsername()));
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        // 比对加密后的密码
        String encrypted = SecurityUtil.encryptPassword(loginDTO.getPassword());
        if (!encrypted.equals(user.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        // 生成 token 并落库
        String token = SecurityUtil.generateToken();
        user.setToken(token);
        user.setUpdated_at(LocalDateTime.now());
        this.updateById(user);
        return new AuthVO(token, user);
    }

    @Override
    public void logout(String authorization) {
        String token = SecurityUtil.resolveToken(authorization);
        if (token == null) {
            return;
        }
        // 根据 token 查询用户并清空 token
        User user = this.getOne(new LambdaQueryWrapper<User>().eq(User::getToken, token));
        if (user != null) {
            user.setToken(null);
            user.setUpdated_at(LocalDateTime.now());
            this.updateById(user);
        }
    }

    @Override
    public AuthVO getUserInfo(String authorization) {
        String token = SecurityUtil.resolveToken(authorization);
        if (token == null) {
            throw new RuntimeException("未登录或 token 无效");
        }
        User user = this.getOne(new LambdaQueryWrapper<User>().eq(User::getToken, token));
        if (user == null) {
            throw new RuntimeException("未登录或 token 无效");
        }
        AuthVO vo = new AuthVO();
        vo.setUserInfo(user);
        return vo;
    }
}
