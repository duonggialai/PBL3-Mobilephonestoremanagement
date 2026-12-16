package com.devteria.demo03.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(999, "Uncategorized"),
    USER_EXITED(1001, "User Exited"),
    USERNAME_INVALID(1002,"Username must be at least 3 charaters"),
    INVALID_PASSWORD(1003,"Password must be at least 8 charaters"),
    INVALID_KEY(1004,"Invalid message key"),
    USER_NOT_EXITED(1005, "User Not Exited"),
    AUTHENTICATED(1006, "Authenticated"),
    ;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    private int code;
    private String message;
}