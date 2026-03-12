package com.example.demo.common.dto;

import com.example.demo.common.exception.BaseResponseCode;
import com.example.demo.common.exception.ResponseCode;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ApiResponse<T> {

    private String code;
    private String message;
    private T data;

    @Builder
    private ApiResponse(String code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .code(BaseResponseCode.SUCCESS.getCode())
                .message(BaseResponseCode.SUCCESS.getMessage())
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> success() {
        return ApiResponse.<T>builder()
                .code(BaseResponseCode.SUCCESS.getCode())
                .message(BaseResponseCode.SUCCESS.getMessage())
                .build();
    }

    public static ApiResponse<?> error(ResponseCode responseCode) {
        return ApiResponse.builder()
                .code(responseCode.getCode())
                .message(responseCode.getMessage())
                .build();
    }

    public static ApiResponse<?> error(ResponseCode responseCode, String message) {
        return ApiResponse.builder()
                .code(responseCode.getCode())
                .message(message)
                .build();
    }
}
