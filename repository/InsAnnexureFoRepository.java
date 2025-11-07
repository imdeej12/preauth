package com.eo2v2.services.claims.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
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

import com.eo2v2.services.claims.dto.PriorityCount;
import com.eo2v2.services.claims.entity.InsAnnexureFoEntity;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


/**
 * Author : Nirvay Version : 1.0, 26 May 2025
 */

@Repository
public interface InsAnnexureFoRepository extends JpaRepository<InsAnnexureFoEntity, UUID>, JpaSpecificationExecutor<InsAnnexureFoEntity> {

    List<InsAnnexureFoEntity> findByIsActiveTrue();

    @Query("SELECT e.priorityType as priorityType, COUNT(e) as count FROM InsAnnexureFoEntity e GROUP BY e.priorityType")
    List<PriorityCount> countByPriorityType();

    Optional<InsAnnexureFoEntity> findByInwardNoAndIsActive(String inwardNo, Boolean isActive);

    Boolean existsByInwardNoAndIsActive(String inwardNo, Boolean isActive);

    Optional<InsAnnexureFoEntity> findByFoIdAndIsActiveTrue(UUID foId);

    Optional<InsAnnexureFoEntity> findByInwardNoAndIsActiveTrue(String inwardNo);

    List<InsAnnexureFoEntity> findByIsActiveTrueAndFoStatusCode(String foStatusCode);

    @Modifying
    @Query("UPDATE InsAnnexureFoEntity i SET i.inwardPickedBy = null, i.inwardPickedByName = null, i.inwardPickedTime = null WHERE i.foStatus != :status AND i.inwardPickedTime < :cutoffTime")
    void unlockStaleInwards(@Param("status") String status, @Param("cutoffTime") LocalDateTime cutoffTime);

    Optional<InsAnnexureFoEntity> findByInwardNoAndInwardPickedByAndIsActiveTrue(String inwardNo, String inwardPickedBy);

    List<InsAnnexureFoEntity> findByIsActiveTrueAndRequestDateAndRequestedFoStatusCode(LocalDateTime requestDate, String requestedFoStatusCodes);

    Optional<InsAnnexureFoEntity> findFirstByInwardPickedByAndIsActiveTrueAndInwardNoNot(String inwardPickedBy, String inwardNo);
    List<InsAnnexureFoEntity> findByInwardPickedByAndIsActiveTrue(String inwardPickedBy);

    Optional<InsAnnexureFoEntity> findFirstByInwardPickedByAndIsActiveTrue(String userId);
}