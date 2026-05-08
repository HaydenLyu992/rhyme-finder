package org.example.unknowproj.common.exception;

import org.example.unknowproj.common.ResultCode;

/**
 * 业务异常
 */
public class BusinessException extends RuntimeException {

    /** 异常码 */
    private final ResultCode resultCode;

    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.resultCode = resultCode;
    }

    public BusinessException(ResultCode resultCode, String message) {
        super(message);
        this.resultCode = resultCode;
    }

    public ResultCode getResultCode() {
        return resultCode;
    }
}
