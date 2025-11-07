package com.eo2v2.services.claims.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Author : aman
 * Version : 1.0, 06 Nov 2025
 */

@Entity
@Table(name = "COMMON_SETTINGS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommonSettingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Integer id;

    @Column(name = "flag_status", nullable = false)
    private Boolean flag;

    @Column(name = "common_code")
    private String commonCode;

    @Column(name = "common_desc")
    private String commonDescription;
}
