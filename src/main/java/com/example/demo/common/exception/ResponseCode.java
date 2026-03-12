package com.example.demo.common.exception;

import org.springframework.http.HttpStatus;

/**
 * 프로젝트 내의 모든 응답 코드 열거형(Enum)이 구현해야 할 공통 인터페이스입니다.
 * 이를 통해 BaseResponseCode, HdecResponseCode 등 도메인/서비스별로 에러 코드를 분리 관리할 수 있습니다.
 */
public interface ResponseCode {
    
    /**
     * @return 비즈니스 응답 코드 (예: "0000", "9101")
     */
    String getCode();
    
    /**
     * @return 사용자에게 보여지거나 로그에 남길 메시지
     */
    String getMessage();
    
    /**
     * @return 이 응답 코드가 발생했을 때 클라이언트에게 내려줄 HTTP 상태 코드 (예: 200, 400, 500)
     */
    HttpStatus getHttpStatus();
}
