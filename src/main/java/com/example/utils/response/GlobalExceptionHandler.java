package com.example.utils.response;

import com.example.utils.response.domain.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * ClassName: GlobalExceptionHandler
 * Description: 全局异常处理，保证异常也返回统一响应体 { code, msg, data }
 *
 * @Author cgp
 * @Version 1.0
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * 处理所有未捕获异常
     */
    @ExceptionHandler(Exception.class)
    public Result<Object> handleException(Exception e) {
        log.error("接口异常：", e);
        return Result.fail(e.getMessage());
    }
}
