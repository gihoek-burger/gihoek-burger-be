package com.umc11th.gihoekburger.global.exception;

import com.umc11th.gihoekburger.global.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(GeneralException.class)
    public ResponseEntity<ApiResponse<Void>> handleGeneralException(GeneralException exception) {
        ErrorCode errorCode = exception.getErrorCode();
        return ResponseEntity.status(errorCode.getStatus()).body(ApiResponse.failure(errorCode));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleUnexpectedException(Exception exception) {
        log.error("처리되지 않은 예외", exception);
        ErrorCode errorCode = ErrorCode.COMMON500;
        return ResponseEntity.status(errorCode.getStatus()).body(ApiResponse.failure(errorCode));
    }

    // Spring MVC가 던지는 예외(검증 실패, 없는 경로 등)도 같은 응답 형식으로 감싼다.
    @Override
    protected ResponseEntity<Object> handleExceptionInternal(
            Exception exception, Object body, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        ErrorCode errorCode = toCommonErrorCode(status);
        String message = errorCode.getMessage();
        if (exception instanceof MethodArgumentNotValidException invalid && invalid.getFieldError() != null) {
            message = invalid.getFieldError().getDefaultMessage();
        }
        return ResponseEntity.status(status).headers(headers).body(ApiResponse.failure(errorCode, message));
    }

    private ErrorCode toCommonErrorCode(HttpStatusCode status) {
        return switch (status.value()) {
            case 401 -> ErrorCode.COMMON401;
            case 403 -> ErrorCode.COMMON403;
            case 404 -> ErrorCode.COMMON404;
            case 405 -> ErrorCode.COMMON405;
            case 415 -> ErrorCode.COMMON415;
            default -> status.is4xxClientError() ? ErrorCode.COMMON400 : ErrorCode.COMMON500;
        };
    }
}
