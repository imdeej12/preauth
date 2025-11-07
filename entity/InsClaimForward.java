package com.eo2v2.services.claims.entity;/*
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
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Author : Deepak Jaiswal
 * Version : 1.0, 07 July 2025
 */
@Entity
@Table(name = "INS_CLAIM_FORWARD")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsClaimForward implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "FORWARD_ID", nullable = false, length = 9)
    private UUID forwardId;

    @Column(name = "CLAIM_ID")
    private String claimId;

    @Column(name = "CLAIM_STAGE")
    private String claimStage;

    @Column(name = "CLAIM_STAGE_CODE")
    private String claimStageCode;

//    @Column(name = "CLAIM_STATUS")
//    private String claimStatus;
//
//    @Column(name = "MODULE_STATUS")
//    private String moduleStatus;

    @Column(name = "FORWARDED_BY")
    private String forwardedBy;

    @Column(name = "FORWARDED_TIME")
    private LocalDateTime forwardedTime;

    @Column(name = "RESPOND_BY")
    private String respondBy;

    @Column(name = "RESPOND_TIME")
    private String respondTime;

    @Column(name = "IS_ACTIVE", columnDefinition = "BIT DEFAULT 1")
    private Boolean isActive;

    @Column(name = "REMARKS")
    private String remarks;

    @Column(name = "REMARKS_TYPE")
    private String remarksType;

    @Column(name = "REJECTION_CLAUSE")
    private String rejectionClause;

    @Column(name = "REJECTION_CLAUSE_CODE")
    private String rejectionClauseCode;
}
