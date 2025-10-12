package com.openplan.app.config;

import com.openplan.common.exception.BusinessException;
import com.openplan.common.exception.ResourceNotFoundException;
import com.openplan.common.exception.SystemException;
import com.openplan.common.exception.ValidationException;
import com.openplan.common.vo.ResData;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.HashMap;
import java.util.Map;

/**
 * 전역 예외 처리기
 * 애플리케이션 전역에서 발생하는 예외를 중앙화하여 처리
 */
@Slf4j
@RestControllerAdvice
@Hidden
public class GlobalExceptionHandler {

    /**
     * 비즈니스 로직 예외 처리
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ResData<Void>> handleBusinessException(BusinessException e) {
        log.warn("비즈니스 로직 예외 발생: errorCode={}, message={}", e.getErrorCode(), e.getMessage());
        
        return ResData.BAD_REQUEST(null, e.getMessage());
    }

    /**
     * 리소스 조회 실패 예외 처리
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ResData<Void>> handleResourceNotFoundException(ResourceNotFoundException e) {
        log.warn("리소스 조회 실패: resourceType={}, resourceId={}, message={}", 
                e.getResourceType(), e.getResourceId(), e.getMessage());
        
        return ResData.NOT_FOUND(null, e.getMessage());
    }

    /**
     * 입력 데이터 검증 예외 처리
     */
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ResData<Void>> handleValidationException(ValidationException e) {
        log.warn("입력 데이터 검증 실패: field={}, errorCode={}, message={}", 
                e.getField(), e.getErrorCode(), e.getMessage());
        
        return ResData.BAD_REQUEST(null, e.getMessage());
    }

    /**
     * 시스템 예외 처리
     */
    @ExceptionHandler(SystemException.class)
    public ResponseEntity<ResData<Void>> handleSystemException(SystemException e) {
        log.error("시스템 예외 발생: errorCode={}, message={}", e.getErrorCode(), e.getMessage(), e);
        
        return ResData.INTERNAL_SERVER_ERROR(null, "시스템 오류가 발생했습니다. 관리자에게 문의하세요.");
    }

    /**
     * @Valid 어노테이션 검증 실패 예외 처리
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResData<Map<String, String>>> handleValidationExceptions(MethodArgumentNotValidException e) {
        log.warn("입력 데이터 검증 실패: {}", e.getMessage());
        
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        
        return ResData.BAD_REQUEST(errors, "입력 데이터가 유효하지 않습니다.");
    }

    /**
     * @Validated 어노테이션 검증 실패 예외 처리
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ResData<Map<String, String>>> handleConstraintViolationException(ConstraintViolationException e) {
        log.warn("제약 조건 위반: {}", e.getMessage());
        
        Map<String, String> errors = new HashMap<>();
        e.getConstraintViolations().forEach(violation -> {
            String fieldName = violation.getPropertyPath().toString();
            String errorMessage = violation.getMessage();
            errors.put(fieldName, errorMessage);
        });
        
        return ResData.BAD_REQUEST(errors, "입력 데이터가 유효하지 않습니다.");
    }

    /**
     * 바인딩 예외 처리
     */
    @ExceptionHandler(BindException.class)
    public ResponseEntity<ResData<Map<String, String>>> handleBindException(BindException e) {
        log.warn("바인딩 예외 발생: {}", e.getMessage());
        
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        
        return ResData.BAD_REQUEST(errors, "입력 데이터가 유효하지 않습니다.");
    }

    /**
     * 잘못된 HTTP 메서드 예외 처리
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ResData<Void>> handleMethodNotSupportedException(HttpRequestMethodNotSupportedException e) {
        log.warn("지원하지 않는 HTTP 메서드: {}", e.getMessage());
        
        return ResData.METHOD_NOT_ALLOWED(null, "지원하지 않는 HTTP 메서드입니다.");
    }

    /**
     * 요청 파라미터 누락 예외 처리
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ResData<Void>> handleMissingParameterException(MissingServletRequestParameterException e) {
        log.warn("필수 파라미터 누락: {}", e.getMessage());
        
        return ResData.BAD_REQUEST(null, "필수 파라미터가 누락되었습니다: " + e.getParameterName());
    }

    /**
     * 파라미터 타입 불일치 예외 처리
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ResData<Void>> handleTypeMismatchException(MethodArgumentTypeMismatchException e) {
        log.warn("파라미터 타입 불일치: {}", e.getMessage());
        
        return ResData.BAD_REQUEST(null, "파라미터 타입이 올바르지 않습니다: " + e.getName());
    }

    /**
     * JSON 파싱 오류 예외 처리
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ResData<Void>> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        log.warn("JSON 파싱 오류: {}", e.getMessage());
        
        return ResData.BAD_REQUEST(null, "요청 데이터 형식이 올바르지 않습니다.");
    }

    /**
     * 404 Not Found 예외 처리
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ResData<Void>> handleNoHandlerFoundException(NoHandlerFoundException e) {
        log.warn("핸들러를 찾을 수 없음: {}", e.getMessage());
        
        return ResData.NOT_FOUND(null, "요청한 리소스를 찾을 수 없습니다.");
    }

    /**
     * IllegalArgumentException 예외 처리
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ResData<Void>> handleIllegalArgumentException(IllegalArgumentException e) {
        log.warn("잘못된 인수: {}", e.getMessage());
        
        return ResData.BAD_REQUEST(null, e.getMessage());
    }

    /**
     * IllegalStateException 예외 처리
     */
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ResData<Void>> handleIllegalStateException(IllegalStateException e) {
        log.warn("잘못된 상태: {}", e.getMessage());
        
        return ResData.CONFLICT(null, e.getMessage());
    }

    /**
     * 기타 모든 예외 처리 (최종 fallback)
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResData<Void>> handleGenericException(Exception e) {
        log.error("예상치 못한 예외 발생: {}", e.getMessage(), e);
        
        return ResData.INTERNAL_SERVER_ERROR(null, "시스템 오류가 발생했습니다. 관리자에게 문의하세요.");
    }
}
