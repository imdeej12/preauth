/**
 *
 */
package com.eo2v2.services.claims.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.eo2v2.services.claims.entity.InsClaimBulkInwardEntity;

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
 * Author : Mujtoba
 * Version : 1.0, 08-August-2025
 */

@Repository
public interface InsClaimBulkInwardRepository extends JpaRepository<InsClaimBulkInwardEntity, UUID>, JpaSpecificationExecutor<InsClaimBulkInwardEntity> {

	@Query(value = """
		    SELECT validate_category AS category, dnf_status AS status, COUNT(*) AS count
		    FROM ins_annexure_claim_inward_dnf
		    WHERE is_active = 1 
		      AND dnf_status IN (:statuses)
		      AND validate_category IN ('PNM', 'Enrollment')
		    GROUP BY validate_category, dnf_status
		    """, nativeQuery = true)
		List<Object[]> getDashboardCounts(@Param("statuses") List<String> statuses);

	
	List<InsClaimBulkInwardEntity>findByBatchNoAndIsActiveTrue(String batchNo);
		
	Optional<InsClaimBulkInwardEntity> findByInwardNoAndIsActiveTrue(String inwardNo);
	
	Optional<InsClaimBulkInwardEntity> findByBatchNo(String batchNo);
	
	List<InsClaimBulkInwardEntity> findByBatchDateBetween(LocalDateTime start, LocalDateTime end);

	List<InsClaimBulkInwardEntity> findByBatchNoAndBatchDateBetween(String batchNo, LocalDateTime start, LocalDateTime end);

}
