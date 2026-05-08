package org.example.unknowproj.common;

/**
 * 统一响应码枚举
 */
public enum ResultCode {

    SUCCESS(200, "success"),
    BAD_REQUEST(400, "请求参数错误"),
    NOT_FOUND(404, "资源不存在"),
    INTERNAL_ERROR(500, "服务器内部错误"),
    INVALID_INPUT(4001, "输入内容不合法"),
    EMPTY_INPUT(4002, "输入内容为空"),
    NO_CHINESE_CHAR(4003, "未检测到中文字符"),
    INPUT_TOO_LONG(4004, "输入内容过长");

    private final int code;
    private final String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
