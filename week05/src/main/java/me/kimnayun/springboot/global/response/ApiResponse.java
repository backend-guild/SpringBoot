package me.kimnayun.springboot.global.response;

import me.kimnayun.springboot.global.exception.BaseErrorCode;

public record ApiResponse<T>(boolean success, String code, String message, T data) {
    // 성공 응답
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, "OK", "요청에 성공했습니다.", data);
    }
    // 실패 응답
    public static ApiResponse<Void> fail(BaseErrorCode errorCode) {
        return new ApiResponse<>(false, errorCode.getCode(), errorCode.getMessage(), null);
    }
}
