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
 * Author : aman
 * Version : 1.0, 28 August 2025
 */

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "ins_annexure_claim_medical_auth_disproc")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InsAnnexureClaimMedicalAuthDisprocEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @Column(name = "dis_proc_id", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID disprocId;

    @Column(name = "claim_id", nullable = false)
    private String claimId;

    @Column(name = "tpa_claim_no_ext", nullable = false, length = 100)
    private String tpaClaimNoExt;

    @Column(name = "dis_proc", nullable = false, length = 15)
    private String disProc;

    @Column(name = "is_final")
    private Boolean isFinal;

    @Column(name = "level1_id", length = 550)
    private String level1Id;

    @Column(name = "level1_code", length = 550)
    private String level1Code;

    @Column(name = "level1_desc")
    private String level1Desc;

    @Column(name = "level2_id", length = 550)
    private String level2Id;

    @Column(name = "level2_code", length = 550)
    private String level2Code;

    @Column(name = "level2_desc")
    private String level2Desc;

    @Column(name = "level3_id", length = 550)
    private String level3Id;

    @Column(name = "level3_code", length = 550)
    private String level3Code;

    @Column(name = "level3_desc")
    private String level3Desc;

    @Column(name = "level4_id", length = 550)
    private String level4Id;

    @Column(name = "level4_code", length = 550)
    private String level4Code;

    @Column(name = "level4_desc")
    private String level4Desc;

    @Column(name = "level5_id", length = 550)
    private String level5Id;

    @Column(name = "level5_code", length = 550)
    private String level5Code;

    @Column(name = "level5_desc")
    private String level5Desc;

    @Column(name = "disproc_code")
    private String disprocCode;

    @Column(name = "disproc_desc")
    private String disprocDesc;

    @Column(name = "disproc_type", length = 30)
    private String disprocType;

    @Column(name = "type_of_operation", length = 50)
    private String typeOfOperation;

    @Column(name = "ped")
    private Boolean ped;

    @Column(name = "declared_in_policy")
    private Boolean declaredInPolicy;
}
