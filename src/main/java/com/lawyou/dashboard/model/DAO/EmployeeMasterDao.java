package com.lawyou.dashboard.model.DAO;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
@AllArgsConstructor
@Data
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

    @PrePersist
    public void onCreate() {
        createdDatetime = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedDatetime = LocalDateTime.now();
    }

    // Explicit getters and setters for id field
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
