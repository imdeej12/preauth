package com.eo2v2.services.claims.repository;/*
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

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.eo2v2.services.claims.entity.InsClaimForward;

/**
 * Author : Deepak Jaiswal
 * Version : 1.0, 08 July 2025
 */
@Repository
public interface InsClaimForwardRepository extends JpaRepository<InsClaimForward, UUID>, JpaSpecificationExecutor<InsClaimForward> {
    List<InsClaimForward> findAllByClaimIdAndRemarksTypeAndIsActive(String claimId, String remarksType, Boolean isActive);
    List<InsClaimForward> findAllByClaimIdAndIsActive(String claimId, Boolean isActive);
 
	// Find all active claims by claimIds
	List<InsClaimForward> findByClaimIdInAndIsActiveTrue(List<String> claimIds);

	// Fetch all distinct claim_stage_codes (for dynamic empty response)
	@Query(value = "SELECT DISTINCT claim_stage_code FROM ins_claim_forward WHERE is_active = 1", nativeQuery = true)
	List<String> findDistinctClaimStageCodeByIsActiveTrue();
}
