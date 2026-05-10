package com.qf.yuelange.archive.common;

import java.io.Serializable;

/**
 * 与小程序约定一致：code === 1 成功；0 失败；401 未登录。
 */
public class ApiResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int CODE_OK = 1;
    /** 管理后台等场景与 HTTP 语义对齐的成功码 */
    public static final int CODE_OK_HTTP = 200;
    public static final int CODE_FAIL = 0;
    public static final int CODE_UNAUTHORIZED = 401;

    private int code;
    private String msg;
    private long time;
    private T data;

    public static <T> ApiResult<T> ok(T data) {
        ApiResult<T> r = new ApiResult<>();
        r.code = CODE_OK;
        r.msg = "ok";
        r.time = System.currentTimeMillis() / 1000;
        r.data = data;
        return r;
    }

    /** 成功且 code=200，供管理后台与 axios 统一约定 */
    public static <T> ApiResult<T> ok200(T data) {
        ApiResult<T> r = new ApiResult<>();
        r.code = CODE_OK_HTTP;
        r.msg = "ok";
        r.time = System.currentTimeMillis() / 1000;
        r.data = data;
        return r;
    }

    public static <T> ApiResult<T> fail(String msg) {
        ApiResult<T> r = new ApiResult<>();
        r.code = CODE_FAIL;
        r.msg = msg == null ? "error" : msg;
        r.time = System.currentTimeMillis() / 1000;
        return r;
    }

    public static <T> ApiResult<T> unauthorized(String msg) {
        ApiResult<T> r = new ApiResult<>();
        r.code = CODE_UNAUTHORIZED;
        r.msg = msg == null ? "请先登录" : msg;
        r.time = System.currentTimeMillis() / 1000;
        return r;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
