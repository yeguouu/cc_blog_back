package com.example.auth.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.auth.domain.User;
import com.example.auth.domain.dto.LoginDTO;
import com.example.auth.domain.vo.AuthVO;

/**
 * ClassName: AuthService
 * Description: 认证服务接口
 *
 * @Author cgp
 * @Version 1.0
 */
public interface AuthService extends IService<User> {

    /**
     * 登录
     *
     * @param loginDTO 用户名密码
     * @return token 与用户信息
     */
    AuthVO login(LoginDTO loginDTO);

    /**
     * 登出
     *
     * @param authorization 请求头 Authorization
     */
    void logout(String authorization);

    /**
     * 根据 token 获取当前用户信息
     *
     * @param authorization 请求头 Authorization
     * @return 用户信息
     */
    AuthVO getUserInfo(String authorization);
}
