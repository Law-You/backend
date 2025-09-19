package com.lawyou.dashboard.model.DTO.Response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@ToString
@Builder
public class BaseResponse<T> {
    private String status;
    private Integer statusCode;
    private String message;
    @JsonInclude
    private T response;

    public BaseResponse(String status, Integer statusCode, String message, T response) {
        this.status = status;
        this.statusCode = statusCode;
        this.message = message;
        this.response = response;
    }

}
