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
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

/**
 * Author : aman
 * Version : 1.0, 06 June 2025
 */

@Entity
@Table(name = "INS_ANNEXURE_PROV_DTL")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true)
public class InsAnnexureProviderEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "user_id", length = 50, nullable = false)
    private String userId;
    //@Column(name = "inward_no", length = 50, nullable = false,unique = true)//as discussed with chinmoy sir.
    @Column(name = "inward_no", length = 50)
    private String inwardNo;

    @Column(name = "corporate", length = 50)
    private String corporate;

    @Column(name = "insurance", length = 50)
    private String insurance;

    @Column(name = "is_save_draft")
    private boolean isSaveDraft;

    @Lob
    @Column(name = "request_payload", nullable = false)
    private String requestPayload;

    @Column(name = "TPA_CLAIM_NO_EXT", length = 100)
    private String tpaClaimNoExt;

}
