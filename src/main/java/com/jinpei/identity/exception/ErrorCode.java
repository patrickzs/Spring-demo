package com.jinpei.identity.exception;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum ErrorCode {
    USER_EXISTED(1001,"User already exists"),
    USER_NOT_EXISTED(1001,"User not exists"),
    INVALID_KEY(1002,"Invalid message key"),
    UNCATEGORIZED_EXCEPTION(9999,"Uncategorized Exception"),
    USERNAME_INVALID(1003,"Username must be at least 3 characters"),
    INVALID_PASSWORD(1004,"Password must be at least 8 characters"),
    UNAUTHENTICATED(1006,"Unauthenticated"),
    ;
    private int code;
    private String message;

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
