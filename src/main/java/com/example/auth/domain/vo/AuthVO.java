package com.example.auth.domain.vo;

import com.example.auth.domain.User;
import lombok.Data;

/**
 * ClassName: AuthVO
 * Description: 认证返回结构 { token, userInfo }
 *
 * @Author cgp
 * @Version 1.0
 */
@Data
public class AuthVO {
    /** 登录 token（getUserInfo 时可为空） */
    private String token;
    /** 用户信息 */
    private User userInfo;

    public AuthVO() {}

    public AuthVO(String token, User userInfo) {
        this.token = token;
        this.userInfo = userInfo;
    }
}
