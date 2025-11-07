package com.eo2v2.services.claims.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.eo2v2.services.claims.dto.InsAnnexureClaimDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

import com.eo2v2.services.claims.entity.InsAnnexureClaimEntity;
import com.eo2v2.services.claims.util.ClaimTypeCount;

/**
 * Author : aman
 * Version : 1.0, 29 May 2025
 */
@Repository
public interface InsAnnexureClaimRepository extends JpaRepository<InsAnnexureClaimEntity, UUID>, JpaSpecificationExecutor<InsAnnexureClaimEntity> {

    @Query(value = " " +
            "SELECT CASE WHEN COUNT(1) > 0 THEN CAST(1 AS BIT) ELSE CAST(0 AS BIT) END " +
            "FROM INS_ANNEXURE_CLAIM WITH (NOLOCK) " +
            "WHERE IS_ACTIVE = 1 " +
            "  AND MEMBER_NO = :memberNo " +
            "  AND POLICY_CODE = :policyCode " +
            "  AND ( " +
            "    :admissionDate BETWEEN ADMISSION_DATE AND DISCHARGE_DATE " +
            "    OR " +
            "    :dischargeDate BETWEEN ADMISSION_DATE AND DISCHARGE_DATE " +
            "  ) " +
            "  AND SERVICE_TYPE = :serviceType " +
            "  AND CLAIM_TYPE = :claimType " +
            "  AND CLAIM_SUB_TYPE = :claimSubType",
            nativeQuery = true)
    boolean isClaimIntimated(
            @Param("memberNo") String memberNo,
            @Param("policyCode") String policyCode,
            @Param("admissionDate") LocalDateTime admissionDate,
            @Param("dischargeDate") LocalDateTime dischargeDate,
            @Param("serviceType") String serviceType,
            @Param("claimType") String claimType,
            @Param("claimSubType") String claimSubType
    );


    List<InsAnnexureClaimEntity> findByClaimStatusAndModuleStatusAndIsActive(String claimStatus, String moduleStatus, boolean isActive);


    Optional<InsAnnexureClaimEntity> findByClaimIdAndIsActive(UUID claimId, boolean active);


    List<InsAnnexureClaimEntity> findByPolicyTypeAndModuleStatusCodeIgnoreCaseAndClaimStatusCodeAndIsActive(String policyType, String moduleStatusCode, String claimStatusCode, Boolean isActive);

    @Query(value = """
            (
                SELECT module_status AS moduleStatus, 'VIP' AS claimType, COUNT(*) AS total
                FROM ins_annexure_claim
                WHERE module_status IN (:statuses)
                  AND is_active = 1
                  AND is_vip = 'Y'
                GROUP BY module_status
            )
            UNION ALL
            (
                SELECT module_status AS moduleStatus, 'Death' AS claimType, COUNT(*) AS total
                FROM ins_annexure_claim
                WHERE module_status IN (:statuses)
                  AND is_active = 1
                  AND is_death_case = 'Y'
                GROUP BY module_status
            )
            UNION ALL
            (
                SELECT module_status AS moduleStatus, 'Senior Citizen' AS claimType, COUNT(*) AS total
                FROM ins_annexure_claim
                WHERE module_status IN (:statuses)
                  AND is_active = 1
                  AND (is_vip IS NULL OR is_vip != 'Y')
                  AND (is_death_case IS NULL OR is_death_case != 'Y')
                GROUP BY module_status
            )
            """, nativeQuery = true)
    List<ClaimTypeCount> countByModuleStatuses(@Param("statuses") List<String> statuses);

    List<InsAnnexureClaimEntity> findByClaimStatusAndModuleStatusAndClaimIdIsNotNullAndIsActive(String claimStatus,
                                                                                                String moduleStatus, Boolean isActive);

    Optional<InsAnnexureClaimEntity> findByTpaClaimNoAndIsActive(String tpaClaimNo, boolean active);

    @Query("SELECT c, d FROM InsAnnexureClaimEntity c " +
            "JOIN InsAnnexureClaimDisProcEntity d ON c.claimId = d.claimId")
    List<Object[]> findPreviousClaim();

    Optional<InsAnnexureClaimEntity> findByTpaClaimNoExtAndIsActive(String tpaClaimNoExt, boolean active);


    Boolean existsByClaimIdAndIsActive(UUID claimId, Boolean isActive);


    List<InsAnnexureClaimEntity> findByClaimStatusCodeAndModuleStatusCodeAndIsActiveTrue(String claimStatusCode,
                                                                                         String moduleStatusCode);


    List<InsAnnexureClaimEntity> findByMemberNoAndIsActive(String memberNo, boolean isActive);

    Optional<InsAnnexureClaimEntity> findByInwardNoAndIsActive(String inwardNo, boolean isActive);

    @Query("SELECT COALESCE(SUM(e.claimAmountAssessed), 0) FROM InsAnnexureClaimEntity e " +
            "WHERE e.isActive = true " +
            "AND e.claimStatus = 'Approved' " +
            "AND (:memberNo IS NULL OR e.memberNo = :memberNo) " +
            "AND (:policyCode IS NULL OR e.policyCode = :policyCode) " +
            "AND (:corporateId IS NULL OR e.corporateId = :corporateId) " +
            "AND (:employeeCode IS NULL OR e.employeeCode = :employeeCode) " +
            "AND (:admissionDate IS NULL OR e.admissionDate <= :admissionDate) " +
            "AND (:serviceType IS NULL OR e.serviceType = :serviceType)" +
            "AND (:claimCategory IS NULL OR e.claimCategory = :claimCategory)")
    BigDecimal findConsumedAmount(@Param("memberNo") String memberNo,
                                  @Param("policyCode") String policyCode,
                                  @Param("corporateId") String corporateId,
                                  @Param("employeeCode") String employeeCode,
                                  @Param("admissionDate") LocalDateTime admissionDate,
                                  @Param("serviceType") String serviceType,
                                  @Param("claimCategory") String claimCategory);


    @Query("SELECT i FROM InsAnnexureClaimEntity i " +
            "WHERE i.isActive = true " +
            "AND (:memberNo IS NULL OR i.memberNo = :memberNo) " +
            "AND (:policyCode IS NULL OR i.policyCode = :policyCode) " +
            "AND (:corporateId IS NULL OR i.corporateId = :corporateId) " +
            "AND (:employeeCode IS NULL OR i.employeeCode = :employeeCode) " +
            "  AND (:admissionDate IS NULL OR i.admissionDate <= :admissionDate) " +
            "  AND (:serviceType IS NULL OR i.serviceType = :serviceType)")
    List<InsAnnexureClaimEntity> fetchConsumedBreakUpDetail(
            @Param("memberNo") String memberNo,
            @Param("policyCode") String policyCode,
            @Param("corporateId") String corporateId,
            @Param("employeeCode") String employeeCode,
            @Param("admissionDate") LocalDateTime admissionDate,
            @Param("serviceType") String serviceType
    );


    // For Pan India (location = null, but documentReceivedBranchLocation not empty)
    List<InsAnnexureClaimEntity> findByPolicyTypeAndClaimStatusCodeAndModuleStatusCodeAndIsActiveTrueAndDocumentReceivedBranchLocationIsNotNullAndDocumentReceivedBranchLocationNot(
            String policyType, String claimStatusCode, String moduleStatusCode, String emptyString);


    // For Specific City
    List<InsAnnexureClaimEntity> findByPolicyTypeAndDocumentReceivedBranchLocationAndClaimStatusCodeAndModuleStatusCodeAndIsActiveTrue(
            String policyType, String documentReceivedBranchLocation, String claimStatusCode, String moduleStatusCode);


    List<InsAnnexureClaimEntity> findByIsActiveTrueAndClaimCategoryAndClaimStatusCodeAndModuleStatusCode(
            String claimCategory, String claimStatusCode, String moduleStatusCode);

    @Query("SELECT c, cl FROM InsAnnexureClaimEntity c " +
            "INNER JOIN InsAnnexureClaimLettersEntity cl ON c.tpaClaimNoExt = cl.claimNo " +
            "WHERE (:policyType IS NULL OR LOWER(c.policyType) = LOWER(:policyType)) " +
            "AND (:memberNo IS NULL OR LOWER(c.memberNo) = LOWER(:memberNo)) " +
            "AND (:claimNo IS NULL OR LOWER(c.tpaClaimNo) = LOWER(:claimNo)) " +
            "AND (:letterType IS NULL OR LOWER(cl.letterType) = LOWER(:letterType)) " +
            "AND (:corporateName IS NULL OR LOWER(c.corporateName) LIKE LOWER(CONCAT('%', :corporateName, '%'))) " +
            "AND (:empCode IS NULL OR LOWER(c.employeeCode) = LOWER(:empCode))")
    Page<Object[]> findClaimsWithLetters(
            @Param("policyType") String policyType,
            @Param("memberNo") String memberNo,
            @Param("claimNo") String claimNo,
            @Param("letterType") String letterType,
            @Param("corporateName") String corporateName,
            @Param("empCode") String empCode,
            Pageable pageable);

    Optional<InsAnnexureClaimEntity> findByTpaClaimNoExtOrInsurerClaimNoExtAndModuleStatusAndIsActive(
            String tpaClaimNoExt,
            String insurerClaimNoExt,
            String moduleStatus,
            boolean isActive
    );

    Optional<InsAnnexureClaimEntity> findByTpaClaimNoExtOrInsurerClaimNoExtAndIsActive(
            String tpaClaimNoExt,
            String insurerClaimNoExt,
            boolean isActive
    );

    List<InsAnnexureClaimEntity> findByTpaHospitalCodeAndIsActive(String tpaHospitalCode, boolean isActive);

    List<InsAnnexureClaimEntity> findByInwardNoInAndIsActiveTrue(List<String> inwardNos);

    Optional<InsAnnexureClaimEntity> findByTpaClaimNoExtAndBillEntryPickedByAndIsActive(String tpaClaimNoExt, String billEntryPickedBy, boolean active);


    @Query("SELECT e.insurerClaimNoExt FROM InsAnnexureClaimEntity e " +
            "WHERE e.isActive = true " +
            "AND UPPER(e.claimSubType) = 'HOSPITALIZATION' " +
            "AND (UPPER(e.claimStatus) NOT LIKE '%CANCELED%' " +
            "AND UPPER(e.claimStatus) NOT LIKE '%CLOSED%' " +
            "AND UPPER(e.claimStatus) NOT LIKE '%WRONGLY%' " +
            "AND UPPER(e.claimStatus) NOT LIKE '%REJECT%' " +
            "AND UPPER(e.claimStatus) NOT LIKE '%WITHDRAWAL%' " +
            "AND UPPER(e.claimStatus) NOT LIKE '%DENIED%') " +
            "AND e.insurerId = :insurerId " +
            "AND e.memberNo = :memberNo " +
            "AND :admissionDate BETWEEN e.admissionDate AND e.dischargeDate " +
            "ORDER BY e.createdDate DESC")
    List<String> findInsurerClaimNoExt(@Param("insurerId") String insurerId,
                                       @Param("memberNo") String memberNo,
                                       @Param("admissionDate") LocalDateTime admissionDate);


    boolean existsByTpaClaimNoAndIsActive(String tpaClaimNo, boolean isActive);

    @Query(value = """
                SELECT MAX(CAST(RIGHT(tpa_claim_no, 7) AS BIGINT))
                FROM ins_annexure_claim
                WHERE LEFT(tpa_claim_no, 2) = :yearPrefix
            """, nativeQuery = true)
    Optional<Long> findMaxSequenceByYearPrefix(@Param("yearPrefix") String yearPrefix);

    @Query(value = """
                SELECT COALESCE(MAX(CAST(RIGHT(TPA_CLAIM_NO, 7) AS BIGINT)), 0) + 1
                FROM INS_ANNEXURE_CLAIM
                WHERE IS_ACTIVE = 1  AND LEFT(TPA_CLAIM_NO, 2) = :yearPrefix
            """, nativeQuery = true)
    Optional<Long> getNextSequenceByYearPrefix(@Param("yearPrefix") String yearPrefix);


    @Query(value = """
                SELECT RIGHT('00' + CAST(COALESCE(MAX(CAST(RIGHT(TPA_CLAIM_NO_EXT, 2) AS INT)), 0) + 1 AS VARCHAR), 2)
                FROM INS_ANNEXURE_CLAIM
                WHERE IS_ACTIVE = 1  AND TPA_CLAIM_NO = :tpaClaimNo
            """, nativeQuery = true)
    String getNextTpaClaimNoExt(@Param("tpaClaimNo") String tpaClaimNo);


    @Query("SELECT c FROM InsAnnexureClaimEntity c " +
            "WHERE c.billEntryPickedTime IS NOT NULL " +
            "AND c.billEntryPickedTime <= :thresholdTime " +
            "AND c.isActive = true " +
            "AND c.billEntryPickedBy IS NOT NULL")
    List<InsAnnexureClaimEntity> findClaimsPickedBeforeOrEqualTo(@Param("thresholdTime") LocalDateTime thresholdTime);

    List<InsAnnexureClaimEntity> findByMemberNoOrTpaClaimNoExtAndIsActiveTrue(String memberNo, String tpaClaimNoExt);
    List<InsAnnexureClaimEntity> findByPolicyCodeAndEmployeeCodeAndIsActiveTrue(String policyCode, String employeeCode);

    Optional<InsAnnexureClaimEntity> findFirstByBillEntryPickedByAndIsActiveTrueAndClaimIdNot(String billEntryPickedBy, UUID claimId);


	@Query("SELECT COALESCE(SUM(e.dpApprovedAmount), 0) FROM InsAnnexureClaimEntity e " +
            "WHERE e.isActive = true " +
            "AND e.claimStatus = 'Approved' " +
            "AND (:memberNo IS NULL OR e.memberNo = :memberNo) " +
            "AND (:policyCode IS NULL OR e.policyCode = :policyCode) ")
    BigDecimal getBlockedAmount(@Param("memberNo") String memberNo, @Param("policyCode") String policyCode);


}
