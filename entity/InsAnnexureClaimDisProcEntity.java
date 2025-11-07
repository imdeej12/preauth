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

package com.eo2v2.services.claims.entity;

import java.io.Serializable;
import java.util.UUID;

import com.eo2v2.services.claims.entity.base.HitpaBaseEntity;
import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Author : MD Dilshad Alam Version : 1.0, 30-May-2025
 */

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "INS_ANNEXURE_CLAIM_DISPROC")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InsAnnexureClaimDisProcEntity extends HitpaBaseEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "CLAIM_DISPROC_ID", nullable = false, unique = true)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID claimDisprocId;

    @Column(name = "TPA_CLAIM_NO_EXT", nullable = false, length = 100)
    private String tpaClaimNoExt;

    @Column(name = "CLAIM_ID", nullable = false)
    private UUID claimId;

    @Column(name = "DIS_PROC", nullable = false)
    private String disProc;

    @Column(name = "DISPROC_TYPE", nullable = false)
    private String disprocType;

    @Column(name = "DISPROC_CODE", nullable = false)
    private String disprocCode;

    @Column(name = "DISPROC_ID", nullable = false)
    private String disprocId;

    @Column(name = "DISPROC_DESC", nullable = false)
    private String disprocDesc;

    @Column(name = "TYPE_OF_OPERATION", nullable = false)
    private String typeOfOperation;

    @Column(name = "PED", nullable = false)
    private String ped;

    @Column(name = "DECLARED_IN_POLICY", nullable = false)
    private String declaredInPolicy;

}
