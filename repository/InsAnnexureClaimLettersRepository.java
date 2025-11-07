package com.eo2v2.services.claims.repository;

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


import com.eo2v2.services.claims.entity.InsAnnexureClaimLettersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Author : aman
 * Version : 1.0, 15 July 2025
 */
@Repository
public interface InsAnnexureClaimLettersRepository extends JpaRepository<InsAnnexureClaimLettersEntity, UUID>, JpaSpecificationExecutor<InsAnnexureClaimLettersEntity> {

    Optional<InsAnnexureClaimLettersEntity> findByClaimLetterIdAndIsActive(UUID claimLetterId,boolean isActive);

    Optional<InsAnnexureClaimLettersEntity> findByClaimNoAndIsActive(String claimNo,boolean isActive);
    
    List<InsAnnexureClaimLettersEntity> findAllByClaimNoAndIsActive(String claimNo,boolean isActive);
}
