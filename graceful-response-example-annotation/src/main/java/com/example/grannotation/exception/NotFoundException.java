package com.example.grannotation.exception;

import com.feiniaojin.gracefulresponse.api.ExceptionMapper;

/**
 * 业务异常，使用 @ExceptionMapper 关联错误码与提示信息。
 * 抛出后由 Graceful Response 全局异常处理封装为统一响应。
 */
@ExceptionMapper(code = "1404", msg = "找不到对象")
public class NotFoundException extends RuntimeException {

    public NotFoundException() {
        super();
    }

    public NotFoundException(String message) {
        super(message);
    }
}
