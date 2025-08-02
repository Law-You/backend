package com.lawyou.dashboard.exception;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.http.HttpStatus;
import java.util.Map;

@Getter
@Setter
@Builder
@ToString
public class ResponseException extends RuntimeException {
    private Integer appErrorCode;
    private String errorMessage;
    private HttpStatus httpStatus = HttpStatus.OK;
    private Map<String,Object> responseData;

    public ResponseException(Integer appErrorCode, String errorMessage) {
        super(errorMessage);
        this.appErrorCode = appErrorCode;
        this.errorMessage = errorMessage;
    }
    public ResponseException(String errorMessage) {
        super(errorMessage);
        this.errorMessage = errorMessage;
        this.appErrorCode = 400;
    }
    public ResponseException(String errorMessage, HttpStatus status) {
        super(errorMessage);
        this.errorMessage = errorMessage;
        this.appErrorCode = 400;
        this.httpStatus = status;
    }

    public ResponseException(Integer appErrorCode, String errorMessage, Map<String,Object> responseData) {
        super(errorMessage);
        this.appErrorCode = appErrorCode;
        this.errorMessage = errorMessage;
        this.responseData =responseData;
    }

    public ResponseException(Integer appErrorCode, String errorMessage, HttpStatus httpStatus, Map<String, Object> responseData) {
        super(errorMessage);
        this.appErrorCode = appErrorCode;
        this.errorMessage = errorMessage;
        this.httpStatus = httpStatus;
        this.responseData = responseData;
    }


    public Integer getErrorCode() {
        return appErrorCode;
    }
    public Map<String,Object> getResponseData() {
        return responseData;
    }
    public HttpStatus getHttpStatus() {
        return this.httpStatus;
    }
}

