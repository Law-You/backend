package com.lawyou.dashboard.model.dao;

import com.lawyou.dashboard.converters.LongListConverter;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    @Column(name = "phone_number")
    private String phoneNumber;
    @Column(name = "user_name")
    private String userName;
    @Column(name = "geo_location_id")
    private Integer geoLocationId;
    @Column(name = "employee_id")
    private String employeeId;
    private String password;
    private String email;
    @Convert(converter = LongListConverter.class)
    @Column(name = "role_ids")
    private List<Long> roles;
    @Column(name = "created_timestamp")
    private Long createdTimestamp;
    @Column(name = "updated_timestamp")
    private Long updatedTimestamp;
    @Column(name = "created_by")
    private Integer createdBy;
    @Column(name = "updated_by")
    private Integer updatedBy;
    @Column(name = "application_source")
    private String applicationSource;
    @Column(name = "is_active")
    private Boolean isActive;
    @Column(name = "is_deleted")
    private Boolean isDeleted;

}
