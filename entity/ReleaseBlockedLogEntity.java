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
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Author : shishupal
 * <p>
 * Version : 1.0, 21 August 2025
 */

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "release_blocked_log")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReleaseBlockedLogEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "release_block_id")
    private UUID releaseBlockId;

    @Column(name = "inward_no", length = 50)
    private String inwardNo;

    @Column(name = "claim_id", length = 50)
    private String claimId;

    @Column(name = "claim_no", length = 100)
    private String claimNo; // TPA claim no Ext

    @Column(name = "picked_by_user_id", length = 50)
    private String pickedByUserId;

    @Column(name = "picked_by_user_name", length = 100)
    private String pickedByUserName;

    @Column(name = "picked_date_time")
    private LocalDateTime pickedDateTime;

    @Column(name = "release_date_time")
    private LocalDateTime releaseDateTime;

    @Column(name = "picked_flag")
    private boolean pickedFlag;

    @Column(name = "released_by", length = 100)
    private String releasedBy;
}

