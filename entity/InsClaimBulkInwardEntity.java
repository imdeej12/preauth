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

package com.eo2v2.services.claims.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import com.eo2v2.services.claims.entity.base.HitpaBaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Author : MD Mujtoba Version : 1.0, 08-August-2025
 */

@Entity
@Table(name = "ins_annexure_claim_inward_bulk")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
public class InsClaimBulkInwardEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "cliam_bulk_inword_id", nullable = false, unique = true)
    private UUID claimBulkInwardId;
    
    
    @Column(name = "batch_no")
    private String batchNo;
    
    @Column(name = "batch_date")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime batchDate;
        
    //==== Sender Information ====
    @Column(name = "receive_via")
    private String receiveVia;

    @Column(name = "sender_name")
    private String name;

    @Column(name = "phone_no")
    private String phoneNo;

    @Column(name = "email_id")
    private String emailId;

    @Column(name = "address_field1")
    private String addressField1;

    @Column(name = "address_field2")
    private String addressField2;

    @Column(name = "locality")
    private String locality;

    @Column(name = "district")
    private String district;

    @Column(name = "city")
    private String city;

    @Column(name = "pin_code")
    private Integer pinCode;

    @Column(name = "state")
    private String state;

    @Column(name = "country")
    private String country;

    @Column(name = "pod_no")
    private String podNo;

    // ==== Document Type ====
    @Column(name = "department")
    private String department;

    @Column(name = "document_type")
    private String documentType;

    @Column(name = "document_sub_type")
    private String documentSubType;

    @Column(name = "no_of_document")
    private Integer noOfDocument;

    // ==== Basic Details ====
    @Column(name = "receive_date_time")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime receiveDateTime;

    @Column(name = "mode_of_receiving")
    private String modeOfReceiving;

    // ==== Batch Details ====
    @Column(name = "inward_no")
    private String inwardNo;

    @Column(name = "member_no")
    private String memberNo;

    @Column(name = "member_name")
    private String memberName;

    @Column(name = "provider_name")
    private String providerName;
    
    @Column(name = "claim_amount", precision = 18, scale = 2)
    private BigDecimal claimAmount;

    @Column(name = "admission_date")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDate admissionDate;

    @Column(name = "status")
    private String status;

    @Column(name = "error_remarks")
    private String errorRemarks;
    
    
    // ==== Claim Details ===
    @Column(name = "claim_no", length = 100)
    private String claimNo;

    @Column(name = "policy_no")
    private String policyNo;

    @Column(name = "corporate_emp_id")
    private String corporateEmpId;

    @Column(name = "corporate_name")
    private String corporateName;

    @Column(name = "patient_name")
    private String patientName;

    @Column(name = "provider_address")
    private String providerAddress;

    @Column(name = "service_type")
    private String serviceType;

    @Column(name = "type_of_admission")
    private String typeOfAdmission;

    @Column(name = "discharge_date")
    private LocalDate dischargeDate;

    @Column(name = "system_of_medicine")
    private String systemOfMedicine;

    @Column(name = "claim_category")
    private String claimCategory;

    @Column(name = "claim_type")
    private String claimType;

    @Column(name = "claim_sub_type")
    private String claimSubType;

    @Column(name = "intimated_by")
    private String intimatedBy;

    @Column(name = "intimate_date")
    private LocalDate intimateDate;

    @Column(name = "relation_with_patient")
    private String relationWithPatient;

    @Column(name = "mobile_no")
    private String mobileNo;

    @Column(name = "is_death")
    private Boolean death;
    
    @Column(name = "death_of_date")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDate deathOfDate;


    @Column(name = "ipd_no")
    private String ipdNo;

    @Column(name = "room_no")
    private String roomNo;

    @Column(name = "initial_or_provisional_diagnosis")
    private String initialOrProvisionalDiagnosis;
}
