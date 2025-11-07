/**
 *
 */
package com.eo2v2.services.claims.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.eo2v2.services.claims.entity.InsClaimInwardDnfEntity;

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
 * Version : 1.0, 07-August-2025
 */

@Repository
public interface InsClaimInwardDnfRepository extends JpaRepository<InsClaimInwardDnfEntity, UUID>, JpaSpecificationExecutor<InsClaimInwardDnfEntity> {

	List<InsClaimInwardDnfEntity> findByDnfStatusAndIsActiveTrueAndValidateCategoryIgnoreCase(String dnfStatus, String validateCategory);
	
	Optional<InsClaimInwardDnfEntity> findByClaimInwardDnfIdAndIsActiveTrue(UUID id);
}
