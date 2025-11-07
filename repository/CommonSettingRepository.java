package com.eo2v2.services.claims.repository;

import com.eo2v2.services.claims.entity.CommonSettingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


/**
 * Author : aman
 * Version : 1.0, 06 Nov 2025
 */

@Repository
public interface CommonSettingRepository extends JpaRepository<CommonSettingEntity, Integer> {
    Optional<CommonSettingEntity> findByCommonDescription(String commonDescription);
}
