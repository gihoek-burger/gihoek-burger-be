package com.umc11th.gihoekburger.global.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

// 응답의 code 값으로 enum 이름을 그대로 사용한다. 도메인 에러는 PROJECT404 형식으로 추가한다.
@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    COMMON400(HttpStatus.BAD_REQUEST, "잘못된 요청입니다."),
    COMMON401(HttpStatus.UNAUTHORIZED, "인증이 필요합니다."),
    COMMON403(HttpStatus.FORBIDDEN, "접근 권한이 없습니다."),
    COMMON404(HttpStatus.NOT_FOUND, "요청한 자원을 찾을 수 없습니다."),
    COMMON405(HttpStatus.METHOD_NOT_ALLOWED, "지원하지 않는 요청 방식입니다."),
    COMMON415(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "지원하지 않는 형식입니다."),
    COMMON500(HttpStatus.INTERNAL_SERVER_ERROR, "서버 오류가 발생했습니다.");

    private final HttpStatus status;
    private final String message;
}
