package com.umc11th.gihoekburger.global.response;

import com.umc11th.gihoekburger.global.exception.ErrorCode;

public record ApiResponse<T>(boolean isSuccess, String code, String message, T result) {

    private static final String SUCCESS_CODE = "COMMON200";
    private static final String SUCCESS_MESSAGE = "성공입니다.";

    public static <T> ApiResponse<T> success(T result) {
        return new ApiResponse<>(true, SUCCESS_CODE, SUCCESS_MESSAGE, result);
    }

    public static ApiResponse<Void> failure(ErrorCode errorCode) {
        return failure(errorCode, errorCode.getMessage());
    }

    public static ApiResponse<Void> failure(ErrorCode errorCode, String message) {
        return new ApiResponse<>(false, errorCode.name(), message, null);
    }
}
