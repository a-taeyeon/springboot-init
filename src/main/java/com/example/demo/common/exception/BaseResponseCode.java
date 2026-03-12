package com.example.demo.common.exception;

import org.springframework.http.HttpStatus;

/**
 * 0000, 9000 대를 Base Response Code로 사용하고
 * 나머지는 서비스 별로 분리해서 사용하기 위한 기본 예외 코드 열거형입니다.
 */
public enum BaseResponseCode implements ResponseCode {
    
    // ======================================
    // 0000: 성공
    // ======================================
    SUCCESS("0000", "성공하였습니다.", HttpStatus.OK),
    
    // ======================================
    // 9100: 클라이언트 요청 오류 (Bad Request / 400)
    // ======================================
    REQUEST_NOT_FOUND("9101", "필수 값이 존재하지 않습니다.", HttpStatus.BAD_REQUEST),
    REQUEST_NOT_SUPPORT_METHOD("9102", "지원하지 않는 요청입니다.", HttpStatus.METHOD_NOT_ALLOWED),
    REQUEST_NOT_READABLE("9103", "처리 할 수 없는 데이터 입니다.", HttpStatus.BAD_REQUEST),
    INVALID_DEFINITION("9104", "데이터 처리 실패", HttpStatus.BAD_REQUEST), // JSON 등 데이터 정의가 잘못됨
    MEDIA_TYPE_NOT_SUPPORTED("9105", "지원하지 않는 형식입니다.", HttpStatus.UNSUPPORTED_MEDIA_TYPE),
    DATA_NOT_FOUND("9106", "조회된 데이터가 없습니다.", HttpStatus.NOT_FOUND), // 리소스 없음
    JSON_CONVERT_EXCEPTION("9107", "결과 json 변환에 실패했습니다", HttpStatus.INTERNAL_SERVER_ERROR),

    // ======================================
    // 9200: 데이터베이스 연동 오류 (Internal Server Error / 500 등)
    // ======================================
    SQL_EXCEPTION("9200", "SQL Exception", HttpStatus.INTERNAL_SERVER_ERROR),
    SQL_INSERT_EXCEPTION("9201", "등록 실패", HttpStatus.INTERNAL_SERVER_ERROR),
    SQL_UPDATE_EXCEPTION("9202", "수정 실패", HttpStatus.INTERNAL_SERVER_ERROR),
    SQL_DELETE_EXCEPTION("9203", "삭제 실패", HttpStatus.INTERNAL_SERVER_ERROR),
    SQL_DUPLICATE_DATA("9204", "데이터 중복", HttpStatus.CONFLICT), // 중복은 409 Conflict

    // ======================================
    // 9300: 인증/인가 오류 (Unauthorized, Forbidden / 401, 403)
    // ======================================
    SUCCESS_AUTH("9300", "인증 성공", HttpStatus.OK),
    INVALID_AUTH("9301", "인증 실패", HttpStatus.UNAUTHORIZED),
    ISSUE_TOKEN("9310", "재발행 실패", HttpStatus.UNAUTHORIZED),
    INCORRECT_TOKEN_TYPE("9302", "토큰 유형이 잘못되었습니다.", HttpStatus.UNAUTHORIZED),
    VERIFY_TOKEN_FAIL("9303", "토큰 유효성 검사에 실패하였습니다.", HttpStatus.UNAUTHORIZED),
    VERIFY_TOKEN_HAS_EXPIRED("9304", "토큰이 만료되었습니다.", HttpStatus.UNAUTHORIZED),

    // ======================================
    // 9400: 사용자/로그인 오류
    // ======================================
    NOT_ACTIVE_USER("9400", "회원정보가 없습니다.", HttpStatus.NOT_FOUND),
    BLOCK_USER("9401", "차단된 사용자 입니다.", HttpStatus.FORBIDDEN),
    UNUSED_USER("9402", "사용자 정보가 없습니다.", HttpStatus.NOT_FOUND), // 코드명 중복 변경
    
    // ======================================
    // 외부 인프라 연동
    // ======================================
    S3_FILE_NOT_FOUND("9410", "파일을 찾을 수 없습니다.", HttpStatus.NOT_FOUND),

    // ======================================
    // 시스템 오류 (9999 등)
    // ======================================
    FAIL("9999", "SYSTEM ERROR", HttpStatus.INTERNAL_SERVER_ERROR);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;

    BaseResponseCode(String code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
