package com.example.utils.response.domain;

/**
 * ClassName: Result
 * Description:
 *
 * @Author cgp
 * @Email chengp5@xiaopeng.com
 * @Create 2026/1/12 16:08
 * @Version 1.0
 */
public class Result<T> {
    private int code;      // 状态码（如 200=成功，500=异常）
    private String msg;    // 提示信息
    private T data;        // 泛型数据

    // 构造方法
    public Result() {}

    public Result(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // 快速成功响应（带数据）
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "Success", data);
    }

    // 快速失败响应（带错误消息）
    public static <T> Result<T> fail(String msg) {
        return new Result<>(500, msg, null);
    }

    // Getter 和 Setter
    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }
    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
}
