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
import java.time.LocalDateTime;
import java.util.UUID;

import com.eo2v2.services.claims.entity.base.HitpaBaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Author : MD Mujtoba Version : 1.0, 6-August-2025
 */

@Entity
@Table(name = "ins_annexure_claim_inward")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
public class InsClaimInwardEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "cliam_inword_id", nullable = false, unique = true)
    private UUID claimInwardId;
    
    @Column(name = "claim_id")
    private String claimId;
    
    @Column(name = "batch_no")
    private String batchNo;
    
    @Column(name = "batch_date")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime batchDate;

	@Column(name="received_via")
	private String receivedVia;
	
	@Column(name="sender_name")
	private String senderName;
	
	/* Images save into DB */	
	@Lob
	@Column(name = "captured_image", columnDefinition = "VARBINARY(MAX)")
	private byte[] capturedImage;

	@Column(name = "image_content_type")
	private String imageContentType;
	
	@Column(name="sender_photo_path")
	private String senderPhotoPath;
	
	@Column(name ="sender_phone_no", length = 10)
	private String senderPhoneNo;

	@Column(name="sender_email_id")
	private String senderEmailId;
	
	@Column(name="sender_secondary_phone")
	private String senderSecondaryPhone;
	
	@Column(name="sender_secondary_emailId", length = 2559)
	private String senderSecondaryEmailId;

	@Column(name="sender_address1",length = 2000)
	private String senderAddress1;

	@Column(name="sender_address2",length = 2000)
	private String senderAddress2;

	@Column(name="sender_locality")
	private String senderLocality;
	
	@Column(name="sender_district")
	private String senderDistrict;
	
	@Column(name="sender_city")
	private String senderCity;
	
	@Column(name="sender_state")
	private String senderState;
	
	@Column(name="sender_country")
	private String senderCountry;

	@Column(name="sender_pin_code", precision = 6)
	private Integer senderPinCode;
	
	private String podNo;
	
	
	/*Document Type*/
    private String department;

    @Column(name = "department_name")
    private String departmentName;

    @Column(name = "document_type")
    private String documentType;

    @Column(name = "document_type_desc")
    private String documentTypeDesc;

    @Column(name = "document_sub_type")
    private String documentSubType;

    @Column(name = "document_sub_type_desc")
    private String documentSubTypeDesc;
     
    @Column(name = "no_of_document")
    private Integer noOfDocument;

    
    /*Basic Details */
    @Column(name = "inward_type")
    private String inwardType;

    @Column(name = "received_date_time")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime receivedDateTime;

    @Column(name = "mode_of_receiving")
    private String modeOfReceiving;

    @Column(name = "receiving_tpa_branch_code")
    private String receivingTpaBranchCode;

    @Column(name = "user_tpa_branch_code")
    private String userTpaBranchCode;

    @Column(name = "insurer_id")
    private String insurerId;

    @Column(name = "insurer_code")
    private String insurerCode;

    @Column(name = "insurer_name")
    private String insurerName;

    @Column(name = "corporate_id")
    private String corporateId;

    @Column(name = "corporate_code")
    private String corporateCode;

    @Column(name = "corporate_name")
    private String corporateName;

    @Column(name = "employee_code")
    private String employeeCode;

    @Column(name = "policy_code")
    private String policyCode;

    @Column(name = "uhid_no")
    private String uhidNo;

    @Column(name = "patient_name")
    private String patientName;
  
    @Column(name = "provider_id")
    private String providerId;

    @Column(name = "provider_code")
    private String providerCode;

    @Column(name = "provider_name")
    private String providerName;

    @Column(name = "provider_address", length = 2000)
    private String providerAddress;

    @Column(name = "inward_no")
    private String inwardNo;

    @Column(name = "inward_status")
    private String inwardStatus;

    @Column(name = "is_dnf")
    private Boolean isDnf;

    @Column(name = "claim_no", length = 100)
    private String claimNo;

    @Column(name = "service_type")
    private String serviceType;

    @Column(name = "type_of_admission")
    private String typeOfAdmission;

    @Column(name = "admission_date_time")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime admissionDateTime;

    @Column(name = "discharge_date_time")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dischargeDateTime;

    @Column(name = "system_of_medicine")
    private String systemOfMedicine;

    @Column(name = "claim_category")
    private String claimCategory;

    @Column(name = "claim_type")
    private String claimType;

    @Column(name = "claim_sub_type")
    private String claimSubType;

    @Column(name = "claim_amount", precision = 18, scale = 2)
    private BigDecimal claimAmount;

    @Column(name = "intimated_by")
    private String intimatedBy;

    @Column(name = "intimation_date_time")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime intimationDateTime;

    @Column(name = "relation_with_patient")
    private String relationWithPatient;

    @Column(name = "primary_mobile_no", length = 10)
    private String primaryMobileNo;

    @Column(name = "primary_email_id")
    private String primaryEmailId;

    @Column(name = "secondary_mobile_no", length = 109)
    private String secondaryMobileNo;

    @Column(name = "secondary_email_id", length = 2559)
    private String secondaryEmailId;

    @Column(name = "is_death")
    private Boolean isDeath;

    @Column(name = "death_date_time")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deathDateTime;

    @Column(name = "ipd_no")
    private String ipdNo;

    @Column(name = "room_no")
    private String roomNo;

    @Column(name = "initial_diagnosis", length = 2000)
    private String initialDiagnosis;
    
    //*Images Details *
    
    @Column(name = "image_upload_status")
	private Boolean imagesStatus;
    
    @Column(name = "image_message")
	private String message;
    
    @Column(name = "image_bytes_url")
	private String bytesUrl;
    
    @Column(name = "image_document_url")
	private String documentUrl;
    
    @Column(name = "image_document_id")
	private String documentId;
   
    @Column(name = "image_doc_foler")
	private String docFolder;
    
    @Column(name = "image_doc_url")
	private String docUrl;
    	
    @Column(name = "hitpa_location")
    private String location;
}
