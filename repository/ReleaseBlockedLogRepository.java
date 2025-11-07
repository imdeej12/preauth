/**
 * 
 */
package com.eo2v2.services.claims.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eo2v2.services.claims.entity.ReleaseBlockedLogEntity;
import org.springframework.stereotype.Repository;

/*
 * com.eo2v2.services.claims.repository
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

/**
 * Author : shishupal Version : 1.0, 25-Aug-2025
 */

@Repository
public interface ReleaseBlockedLogRepository extends JpaRepository<ReleaseBlockedLogEntity, UUID> {

    List<ReleaseBlockedLogEntity> findByInwardNoAndPickedByUserIdAndPickedFlagTrue(String inwardNo, String userId);

    List<ReleaseBlockedLogEntity> findByClaimIdAndPickedByUserIdAndPickedFlagTrue(String claimId,String userId);

    //Find the latest active pick log for an inwardNo
    Optional<ReleaseBlockedLogEntity> findTopByInwardNoAndPickedFlagTrueOrderByPickedDateTimeDesc(String inwardNo);

    //Find the latest active pick log for an claimNo [TpaClaimNoExt]
    Optional<ReleaseBlockedLogEntity> findTopByClaimNoAndPickedFlagTrueOrderByPickedDateTimeDesc(String claimNo);
}
