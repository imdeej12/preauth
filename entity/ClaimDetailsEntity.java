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

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Author : aman
 * Version : 1.0, 27 August 2025
 */


@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClaimDetailsEntity implements Serializable {

    @Column(name = "parent_claim_no")
    private String parentClaimNo;

    @Column(name = "claim_no", length = 100)
    private String claimNo;

    @Column(name = "doa")
    private LocalDateTime doa;

    @Column(name = "dod")
    private LocalDateTime dod;

    @Column(name = "claim_category")
    private String claimCategory;

    @Column(name = "service_type")
    private String serviceType;

    @Column(name = "claim_type")
    private String claimType;

    @Column(name = "claim_sub_type")
    private String claimSubType;

    @Column(name = "preauth_app_amt")
    private String preauthAppAmt;

    @Column(name = "is_discharge")
    private String isDischarge;

}
