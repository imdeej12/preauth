package com.eo2v2.services.claims.entity;
/*
 * com.eo2v2.services.claims.entity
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

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.eo2v2.services.claims.entity.base.HitpaBaseEntity;
import com.eo2v2.services.claims.util.enums.InwardType;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Author : Nirvay Bikram
 * Version : 1.0, 26 May 2025
 */

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "INS_ANNEXURE_FO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsAnnexureFoEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "FO_ID", nullable = false)
    private UUID foId;

    // OneToMany: A parent can have many child records
    @OneToMany(mappedBy = "insAnnexureFo", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<InsAnnexureFoDetailEntity> files;

    @Column(name = "INWARD_NO", length = 50, nullable = false, unique = true)
    private String inwardNo;

    @Column(name = "TPA_CODE", length = 50)
    private String tpaCode;

    @Column(name = "TPA_NAME", length = 100)
    private String tpaName;

    @Column(name = "TPA_BRANCH_CODE", length = 50)
    private String tpaBranchCode;

    @Column(name = "TPA_BRANCH_NAME", length = 100)
    private String tpaBranchName;

    @Column(name = "TPA_BRANCH_STATE_CODE", length = 50)
    private String tpaBranchStateCode;

    @Column(name = "TPA_BRANCH_STATE_NAME", length = 100)
    private String tpaBranchStateName;

    @Column(name = "TPA_BRANCH_CITY_CODE", length = 50)
    private String tpaBranchCityCode;

    @Column(name = "TPA_BRANCH_CITY_NAME", length = 100)
    private String tpaBranchCityName;

    @Column(name = "HOSPITAL_CODE", length = 50)
    private String hospitalCode;

    @Column(name = "HOSPITAL_NAME", length = 100)
    private String hospitalName;

    @Column(name = "HOSPITAL_CITY_CODE", length = 50)
    private String hospitalCityCode;

    @Column(name = "HOSPITAL_CITY_NAME", length = 100)
    private String hospitalCityName;

    @Column(name = "HOSPITAL_STATE_CODE", length = 50)
    private String hospitalStateCode;

    @Column(name = "HOSPITAL_STATE", length = 100)
    private String hospitalState;

    @Column(name = "RECEIVED_DATE")
    private LocalDateTime receivedDate;

    @Column(name = "RECEIVED_ITEM", length = 100)
    private String receivedItem;

    @Column(name = "RECEIVED_ITEM_TYPE", length = 100)
    private String receivedItemType;

    @Column(name = "NO_OF_DOCS")
    private Integer noOfDocs;

    @Column(name = "FROM_EMAIL_ID")
    private String fromEmailId;

    @Column(name = "EMAIL_SUBJECT")
    private String emailSubject;

    @Column(name = "EMAIL_BODY", columnDefinition = "TEXT")
    private String emailBody;

    @Column(name = "PRIORITY_TYPE", length = 50)
    private String priorityType;

    @Column(name = "TPA_CLAIM_NO_EXT", length = 100)
    private String tpaClaimNoExt;

    @Column(name = "INSURER_CLAIM_NO_EXT", length = 100)
    private String insurerClaimNoExt;

    @Column(name = "MEMBER_NO", length = 100)
    private String memberNo;

    @Column(name = "POLICY_CODE", length = 100)
    private String policyCode;

    @Column(name = "POLICY_TYPE", length = 100)
    private String policyType;

    @Column(name = "EMP_CODE", length = 100)
    private String empCode;

    @Column(name = "CORPORATE_ID", length = 100)
    private String corporateId;

    @Column(name = "CORPORATE_NAME")
    private String corporateName;

    @Column(name = "USER_ID", length = 100, nullable = false, unique = false)
    private String userId;

    @Column(name = "COUNTRY_CODE", nullable = false)
    private String countryCode;

    @Column(name = "USERNAME")
    private String userName;

    @Column(name = "INWARD_PICKED_BY")
    private String inwardPickedBy;

    @Column(name = "INWARD_TYPE")
    @Enumerated(EnumType.STRING)
    private InwardType inwardType;

    @Column(name = "FO_STATUS")
    private String foStatus;

    @Column(name = "FO_STATUS_CODE")
    private String foStatusCode;

    @Column(name = "REMARKS")
    private String remarks;

    @Column(name = "INWARD_PICKED_TIME")
    private LocalDateTime inwardPickedTime;

    @Column(name = "HOSPITAL_ADDRESS")
    private String hospitalAddress;

    @Column(name = "COMMUNICATION_MODE")
    private String communicationMode;

    @Version
    @Column(name = "version")
    private Long version;

    @Column(name = "INWARD_PICKED_BY_NAME")
    private String inwardPickedByName;

    @Column(name = "IS_VALID_PROVIDER")
    private Boolean isValidProvider;

    @Column(name = "HOSPITAL_DISTRICT_NAME")
    private String hospitalDistrictName;

    @Column(name = "HOSPITAL_DISTRICT_ID")
    private String hospitalDistrictId;

    @Column(name = "FOLDER_ID")
    private String folderId;

    @Column(name = "REQ_FO_STATUS")
    private String requestedFoStatus;

    @Column(name = "REQ_FO_STATUS_CODE")
    private String requestedFoStatusCode;

    @Column(name = "REQ_DATE")
    private LocalDateTime requestDate;

    @Column(name = "REQ_ACTION", nullable = false, columnDefinition = "BIT DEFAULT 0")
    private boolean requestAction;

}
