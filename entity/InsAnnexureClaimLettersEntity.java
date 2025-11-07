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
 * Version : 1.0, 15 July 2025
 */

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "ins_annexure_claim_letters")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsAnnexureClaimLettersEntity extends HitpaBaseEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "claim_letter_id", updatable = false, nullable = false)
    private UUID claimLetterId;

    @Column(name = "CLAIM_ID")
    private String claimId;

    @Column(name = "uhid_number")
    private String uhidNumber;

    @Column(name = "claim_no_ext", length = 100)
    private String claimNo;

    @Column(name = "letter_type")
    private String letterType;

    @Column(name = "doc_extension")
    private String docExtension;

    @Column(name = "status")
    private Boolean status;

    @Column(name ="message")
    private String message;

    @Column(name ="document_id")
    private String documentId;

    @Column(name ="bytes_url")
    private String bytesUrl;

    @Column(name ="document_url")
    private String documentUrl;
}
