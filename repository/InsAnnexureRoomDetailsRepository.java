package com.eo2v2.services.claims.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.eo2v2.services.claims.entity.InsAnnexureRoomDetailsEntity;

/**
 * Author : aman
 * Version : 1.0, 06 June 2025
 */

@Repository
public interface InsAnnexureRoomDetailsRepository extends JpaRepository<InsAnnexureRoomDetailsEntity, UUID>, JpaSpecificationExecutor<InsAnnexureRoomDetailsEntity> {
    Optional<InsAnnexureRoomDetailsEntity> findByIdAndIsActive(UUID id,Boolean isActive);
}
