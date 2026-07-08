package com.example.auth.domain.dto;

import lombok.Data;

/**
 * ClassName: LoginDTO
 * Description: 登录请求参数
 *
 * @Author cgp
 * @Version 1.0
 */
@Data
public class LoginDTO {
    /** 用户名 */
    private String username;
    /** 密码（明文，服务端加密比对） */
    private String password;
}
