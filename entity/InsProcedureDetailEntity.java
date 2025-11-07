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
 * Version : 1.0, 19 June 2025
 */


@Entity
@Table(name = "ins_annexure_procedure_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true)
public class InsProcedureDetailEntity extends HitpaBaseEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private UUID id;

    @Column(name = "claim_id")
    private UUID claimId;

    @Column(name = "type")
    private String detailsType;

    @Column(name = "level1", length = 200)
    private String level1;

    @Column(name = "level1_id", length = 200)
    private String level1Id;

    @Column(name = "level2", length = 200)
    private String level2;

    @Column(name = "level2_id", length = 200)
    private String level2Id;

    @Column(name = "level3", length = 200)
    private String level3;

    @Column(name = "level3_id", length = 200)
    private String level3Id;

    @Column(name = "icd10_pcs", length = 200)
    private String icd10Pcs;

    @Column(name = "type_of_operation", length = 200)
    private String typeOfOperation;

    @Column(name = "procedure_type", length = 200)
    private String procedureType;

    @Column(name = "is_ped", nullable = false)
    private boolean ped;

    @Column(name = "declared_in_policy", nullable = false)
    private boolean declaredInPolicy;

    @Column(name = "medical_details_id", insertable = false, updatable = false)
    private UUID medicalDetailsId;

}
