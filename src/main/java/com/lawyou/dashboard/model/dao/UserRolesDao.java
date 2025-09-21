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
@Table(name = "user_roles")
public class UserRolesDao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "role_name")
    private String roleName;
    @Convert(converter = LongListConverter.class)
    @Column(name = "permissions")
    private List<Long> permissions;
    @Column(name = "created_timestamp")
    private Long createdTimestamp;
    @Column(name = "updated_timestamp")
    private Long updatedTimestamp;
    @Column(name = "is_active")
    private Boolean isActive;
    @Column(name = "created_by")
    private Long createdBy;
    @Column(name = "updated_by")
    private Long updatedBy;
    @Column(name = "application_source")
    private String applicationSource;
}
