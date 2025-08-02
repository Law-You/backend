package com.lawyou.dashboard.model.DAO;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "employee_master")
public class EmployeeMasterDao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Column(name = "mobile_number")
    private String mobileNumber;

    private String email;

    @Column(name = "mobile_country_code")
    private String mobileCountryCode = "+91";

    private byte status;

    @Column(name = "created_datetime", updatable = false)
    private LocalDateTime createdDatetime;

    @Column(name = "updated_datetime")
    private LocalDateTime updatedDatetime;

    @Column(name = "updated_by")
    private String updatedBy;

    @Column(name = "role_master_id")
    private Integer roleMasterId;

    @Column(name = "password")
    private String password;



}
