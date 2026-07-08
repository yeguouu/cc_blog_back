package com.example.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/**
 * ClassName: SecurityUtil
 * Description: 安全工具类，提供密码 SHA-256 加密与登录 token 生成
 *
 * @Author cgp
 * @Version 1.0
 */
public class SecurityUtil {

    private SecurityUtil() {}

    /**
     * 使用 SHA-256 对明文密码进行加密
     *
     * @param raw 明文密码
     * @return 十六进制加密串
     */
    public static String encryptPassword(String raw) {
        if (raw == null) {
            return null;
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(raw.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                String hex = Integer.toHexString(b & 0xff);
                if (hex.length() == 1) {
                    sb.append('0');
                }
                sb.append(hex);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("密码加密失败", e);
        }
    }

    /**
     * 生成登录 token（UUID 去掉分隔符）
     *
     * @return token 字符串
     */
    public static String generateToken() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 从请求头 Authorization: Bearer <token> 中解析出纯 token
     *
     * @param authorization 请求头值
     * @return token，解析失败返回 null
     */
    public static String resolveToken(String authorization) {
        if (authorization == null || authorization.trim().isEmpty()) {
            return null;
        }
        String value = authorization.trim();
        if (value.startsWith("Bearer ")) {
            return value.substring(7).trim();
        }
        return value;
    }
}
