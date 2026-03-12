package com.example.demo.common.exception;

import com.example.demo.common.dto.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ApiResponse<?>> handleCustomException(CustomException e) {
        log.warn("CustomException: {}", e.getMessage());
        return ResponseEntity
                .status(e.getResponseCode().getHttpStatus())
                .body(ApiResponse.error(e.getResponseCode(), e.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        log.warn("Validation error: {}", e.getMessage());
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .findFirst()
                .orElse(BaseResponseCode.REQUEST_NOT_FOUND.getMessage());
        return ResponseEntity
                .status(BaseResponseCode.REQUEST_NOT_FOUND.getHttpStatus())
                .body(ApiResponse.error(BaseResponseCode.REQUEST_NOT_FOUND, message));
    }

    @ExceptionHandler(BindException.class)
    public ResponseEntity<ApiResponse<?>> handleBindException(BindException e) {
        log.warn("Bind error: {}", e.getMessage());
        return ResponseEntity
                .status(BaseResponseCode.REQUEST_NOT_READABLE.getHttpStatus())
                .body(ApiResponse.error(BaseResponseCode.REQUEST_NOT_READABLE));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<?>> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {
        log.warn("Type mismatch: {}", e.getMessage());
        return ResponseEntity
                .status(BaseResponseCode.INVALID_DEFINITION.getHttpStatus())
                .body(ApiResponse.error(BaseResponseCode.INVALID_DEFINITION));
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiResponse<?>> handleHttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException e) {
        log.warn("Method not allowed: {}", e.getMessage());
        return ResponseEntity
                .status(BaseResponseCode.REQUEST_NOT_SUPPORT_METHOD.getHttpStatus())
                .body(ApiResponse.error(BaseResponseCode.REQUEST_NOT_SUPPORT_METHOD));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleException(Exception e) {
        log.error("Unhandled exception: ", e);
        return ResponseEntity
                .status(BaseResponseCode.FAIL.getHttpStatus())
                .body(ApiResponse.error(BaseResponseCode.FAIL));
    }
}
