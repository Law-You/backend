package com.lawyou.dashboard.model.dao;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Data
@ToString
@Table(name = "application_properties")
public class ApplicationPropertiesDao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "property_name")
    private String propertyName;

    @Column(name = "property_value")
    private String propertyValue;

    @Column(name = "property_type")
    private String propertyType;

    @Column(name = "description")
    private String description;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "created_timestamp")
    private Long createdTimestamp;

    @Column(name = "updated_timestamp")
    private Long updatedTimestamp;

    @Column(name = "created_by")
    private Integer createdBy;

    @Column(name = "updated_by")
    private Integer updatedBy;

    private Integer service;

    private String platform;
}
