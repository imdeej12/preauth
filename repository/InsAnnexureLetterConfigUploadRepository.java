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

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.eo2v2.services.claims.entity.InsAnnexureLetterConfigUploadEntity;

/**
 * Author : aman
 * Version : 1.0, 29 July 2025
 */
@Repository
public interface InsAnnexureLetterConfigUploadRepository extends JpaRepository<InsAnnexureLetterConfigUploadEntity, UUID>, JpaSpecificationExecutor<InsAnnexureLetterConfigUploadEntity> {

    Optional<InsAnnexureLetterConfigUploadEntity> findByLetterConfigIdAndIsActive(UUID letterConfigId, Boolean isActive);

    @Query("""
            SELECT e
            FROM InsAnnexureLetterConfigUploadEntity e
            WHERE TRIM(e.letterTypeCode) = TRIM(:letterTypeCode)
              AND (
                   (TRIM(e.insuranceId) = TRIM(:insuranceId) OR e.corporateId IS NULL)
                   OR
                   (TRIM(e.corporateId) = TRIM(:corporateId) OR e.insuranceId IS NULL)
                  )
            ORDER BY e.createdDate DESC
            """)
    List<InsAnnexureLetterConfigUploadEntity> findFirstByFilters(
            @Param("insuranceId") String insuranceId,
            @Param("corporateId") String corporateId,
            @Param("letterTypeCode") String letterTypeCode
    );
} 