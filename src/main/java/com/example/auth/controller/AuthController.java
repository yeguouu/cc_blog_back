package com.example.auth.controller;

import com.example.auth.domain.dto.LoginDTO;
import com.example.auth.domain.vo.AuthVO;
import com.example.auth.service.AuthService;
import com.example.utils.response.domain.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * ClassName: AuthController
 * Description: 认证模块入口，前缀 /auth
 *
 * @Author cgp
 * @Version 1.0
 */
@RestController
@RequestMapping("/auth")
@Slf4j
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * 登录
     */
    @PostMapping("/login")
    public Result<AuthVO> login(@RequestBody LoginDTO loginDTO) {
        return Result.success(authService.login(loginDTO));
    }

    /**
     * 登出
     */
    @PostMapping("/logout")
    public Result<Object> logout(@RequestHeader(value = "Authorization", required = false) String authorization) {
        authService.logout(authorization);
        return Result.success(null);
    }

    /**
     * 获取当前登录用户信息
     */
    @GetMapping("/userinfo")
    public Result<AuthVO> getUserInfo(@RequestHeader(value = "Authorization", required = false) String authorization) {
        return Result.success(authService.getUserInfo(authorization));
    }
}
