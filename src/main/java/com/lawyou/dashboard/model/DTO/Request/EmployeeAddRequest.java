package com.lawyou.dashboard.model.DTO.Request;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class EmployeeAddRequest {
    private String name;
    private String mobileNumber;
    private String email;
    private Integer mobileCountryCode;
    private Integer status;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "Asia/Kolkata")
    private Date createdDatetime;
    private Integer roleMasterId;
    private String password;
}
