package com.eo2v2.services.claims.entity;

/*
 * com.eo2v2.services.claims.entity
 *
 * Copyright (c) 2006-2009 Track Four Infotec (I) Pvt. Ltd. All Rights Reserved.
 *
 * This software is the confidential and proprietary information of Track
 * Four Infotec (I) Pvt. Ltd. ("Confidential Information"). You shall not
 * disclose such Confidential Information and shall use it only in
 * accordance with the terms of the license agreement you entered into
 * with Track4.
 *
 * TRACK4 MAKES NO REPRESENTATIONS OR WARRANTIES ABOUT THE SUITABILITY OF
 * THE SOFTWARE, EITHER EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED
 * TO THE IMPLIED WARRANTIES OF MERCHANTABILITY, FITNESS FOR A
 * PARTICULAR PURPOSE, OR NON-INFRINGEMENT. TRACK4 SHALL NOT BE LIABLE FOR
 * ANY DAMAGES SUFFERED BY LICENSEE AS A RESULT OF USING, MODIFYING OR
 * DISTRIBUTING THIS SOFTWARE OR ITS DERIVATIVES.
 */

import com.eo2v2.services.claims.entity.base.HitpaBaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

/**
 * Author : Nirvay Bikram
 * Version : 1.0, 30 May 2025
 */

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "INS_MEM_POL_PROV_API_LOG")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsMemPolProvApiLogEntity extends HitpaBaseEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id; // Auto-incremented primary key

    @Column(name = "api_call_uuid", nullable = false, unique = true)
    private UUID apiCallUuid; // Universally unique ID for traceability

    @Column(name = "user_id", nullable = false)
    private Long userId; // ID of user who triggered the API call

    @Column(name = "api_name")
    private String apiName; // Short name or label for the API

    @Column(name = "api_url")
    private String apiUrl; // Full API endpoint URL

    @Column(name = "api_request_payload", columnDefinition = "TEXT")
    private String apiRequestPayload; // JSON request sent

    @Column(name = "api_response_payload", columnDefinition = "TEXT")
    private String apiResponsePayload; // JSON response received

    @Column(name = "api_status_code")
    private String apiStatusCode; // HTTP status code

    @Column(name = "api_call_datetime")
    private String apiCallDateTime; // Time of API call (consider using LocalDateTime ideally)

    @Column(name = "api_response_time_ms")
    private String apiResponseTimeMs; // Response time in ms

    @Column(name = "api_error_message")
    private String apiErrorMessage; // Error message if any

    @Column(name = "ip_address", nullable = false)
    private String ipAddress;

}
