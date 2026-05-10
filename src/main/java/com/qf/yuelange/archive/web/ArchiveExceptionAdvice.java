package com.qf.yuelange.archive.web;

import com.qf.yuelange.archive.common.ApiResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackages = "com.qf.guidangyun.archive.controller")
public class ArchiveExceptionAdvice {

    @ExceptionHandler(IllegalArgumentException.class)
    public ApiResult<Void> badArg(IllegalArgumentException e) {
        return ApiResult.fail(e.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ApiResult<Void> state(IllegalStateException e) {
        return ApiResult.fail(e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ApiResult<Void> other(Exception e) {
        return ApiResult.fail(e.getMessage() == null ? "服务器错误" : e.getMessage());
    }
}
