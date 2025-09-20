package com.jinpei.identity.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data

public class AppException extends RuntimeException {
    private ErrorCode errorCode;

    public AppException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }
}
