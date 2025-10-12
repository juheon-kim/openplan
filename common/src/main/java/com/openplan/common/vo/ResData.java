package com.openplan.common.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * 응답 데이터 래퍼
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResData<T> {
    
    private String code;
    private String message;
    private T data;
    
    public static <T> ResponseEntity<ResData<T>> SUCCESS(T data, String message) {
        ResData<T> response = ResData.<T>builder()
                .code("200")
                .message(message)
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    public static <T> ResponseEntity<ResData<T>> ACCEPTED(T data, String message) {
        ResData<T> response = ResData.<T>builder()
                .code("202")
                .message(message)
                .data(data)
                .build();
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }
    
    public static <T> ResponseEntity<ResData<T>> BAD_REQUEST(T data, String message) {
        ResData<T> response = ResData.<T>builder()
                .code("400")
                .message(message)
                .data(data)
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    
    public static <T> ResponseEntity<ResData<T>> UNAUTHORIZED(T data, String message) {
        ResData<T> response = ResData.<T>builder()
                .code("401")
                .message(message)
                .data(data)
                .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
    
    public static <T> ResponseEntity<ResData<T>> FORBIDDEN(T data, String message) {
        ResData<T> response = ResData.<T>builder()
                .code("403")
                .message(message)
                .data(data)
                .build();
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }
    
    public static <T> ResponseEntity<ResData<T>> NOT_FOUND(T data, String message) {
        ResData<T> response = ResData.<T>builder()
                .code("404")
                .message(message)
                .data(data)
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
    
    public static <T> ResponseEntity<ResData<T>> METHOD_NOT_ALLOWED(T data, String message) {
        ResData<T> response = ResData.<T>builder()
                .code("405")
                .message(message)
                .data(data)
                .build();
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(response);
    }
    
    public static <T> ResponseEntity<ResData<T>> CONFLICT(T data, String message) {
        ResData<T> response = ResData.<T>builder()
                .code("409")
                .message(message)
                .data(data)
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
    
    public static <T> ResponseEntity<ResData<T>> INTERNAL_SERVER_ERROR(T data, String message) {
        ResData<T> response = ResData.<T>builder()
                .code("500")
                .message(message)
                .data(data)
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
    
    public static <T> ResponseEntity<ResData<T>> ERROR(String message) {
        return INTERNAL_SERVER_ERROR(null, message);
    }
}