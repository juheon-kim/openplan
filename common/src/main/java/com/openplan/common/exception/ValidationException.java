package com.openplan.common.exception;

/**
 * 입력 데이터 검증 예외
 * 요청 데이터의 유효성 검증 실패 시 발생
 */
public class ValidationException extends RuntimeException {
    
    private final String field;
    private final String errorCode;
    
    public ValidationException(String message) {
        super(message);
        this.field = null;
        this.errorCode = "VALIDATION_ERROR";
    }
    
    public ValidationException(String field, String message) {
        super(message);
        this.field = field;
        this.errorCode = "VALIDATION_ERROR";
    }
    
    public ValidationException(String field, String errorCode, String message) {
        super(message);
        this.field = field;
        this.errorCode = errorCode;
    }
    
    public String getField() {
        return field;
    }
    
    public String getErrorCode() {
        return errorCode;
    }
}
