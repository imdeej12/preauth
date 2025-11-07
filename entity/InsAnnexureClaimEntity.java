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

import com.eo2v2.services.claims.entity.base.HitpaBaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.DynamicInsert;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Author : aman
 * Version : 1.0, 29 May 2025
 */


@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "INS_ANNEXURE_CLAIM")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@DynamicInsert
public class InsAnnexureClaimEntity extends HitpaBaseEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "CLAIM_ID")
    private UUID claimId;

    @Column(name = "INWARD_NO", length = 30)
    private String inwardNo;

    @Column(name = "ANX_NO", length = 100)
    private String anxNo;

    @Column(name = "INSURER_ID", length = 30, nullable = false)  // should be not null
    private String insurerId;

    @Column(name = "INSURER_NAME", length = 30)
    private String insurerName;

    @Column(name = "TPA_ID", length = 30)
    private String tpaId;

    @Column(name = "TPA_NAME", length = 200, nullable = false) // should be not null
    private String tpaName;

    @Column(name = "TPA_CODE", length = 20, nullable = false) // should be not null
    private String tpaCode;

    @Column(name = "TPA_CLAIM_NO", length = 100, nullable = false)
    private String tpaClaimNo;

    @Column(name = "TPA_CLAIM_NO_EXT", length = 100, nullable = false, unique = true)
    private String tpaClaimNoExt;

    @Column(name = "INSURER_CLAIM_NO", length = 30)
    private String insurerClaimNo;

    @Column(name = "INSURER_CLAIM_NO_EXT", length = 30)
    private String insurerClaimNoExt;

    @Column(name = "PARENT_CLAIM_NO_EXT", length = 30)
    private String parentClaimNoExt;

    @Column(name = "DNF_CLAIM_NO", length = 30)
    private String dnfClaimNo;

    @Column(name = "CLAIM_CATEGORY", length = 20, nullable = false) // should be not null
    private String claimCategory;

    @Column(name = "CLAIM_CATEGORY_CODE", length = 20)
    private String claimCategoryCode;

    @Column(name = "SERVICE_TYPE", length = 25, nullable = false) // should be not null
    private String serviceType;

    @Column(name = "CLAIM_TYPE", length = 20)
    private String claimType;

    @Column(name = "CLAIM_TYPE_CODE")
    private String claimTypeCode;

    @Column(name = "CLAIM_SUB_TYPE", length = 30)
    private String claimSubType;

    @Column(name = "CLAIM_SUB_TYPE_CODE")
    private String claimSubTypeCode;

    @Column(name = "LAST_DOCUMENT_RECEIVED", nullable = false) // should be not null
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastDocumentReceived;

    @Column(name = "DOCUMENT_RECEIVED_BRANCH_LOCATION", nullable = false)
    private String documentReceivedBranchLocation;

    @Column(name = "DOCUMENT_RECEIVED_BRANCH_LOCATION_CODE", nullable = true)
    private String documentReceivedBranchLocationCode;

    @Column(name = "LAST_DOC_REF_NO", length = 50)
    private String lastDocRefNo;

    @Column(name = "CLAIM_INTIMATION_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime claimIntimationDate;

    @Column(name = "CLAIM_RECEIVE_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime claimReceiveDate;

    @Column(name = "LAST_MODIFICATION_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastModificationTime;

    @Column(name = "CLAIM_STATUS", length = 500, nullable = false) // should be not null
    private String claimStatus;

    @Column(name = "CLAIM_STATUS_CODE", length = 500, nullable = false) // should be not null
    private String claimStatusCode;

    @Column(name = "PREV_MODULE_STATUS", length = 50)
    private String prevModuleStatus;

    @Column(name = "MODULE_STATUS", length = 50, nullable = false) // should be not null
    private String moduleStatus;

    @Column(name = "MODULE_STATUS_CODE", length = 50, nullable = false) // should be not null
    private String moduleStatusCode;

    @Column(name = "MODE_COMMUNICATION", length = 50)
    private String modeCommunication;

    @Column(name = "INTIMATED_BY", length = 50)
    private String intimatedBy;

    @Column(name = "INTIMATED_BY_RELATION_PATIENT", length = 50)
    private String intimatedByRelationPatient;

    @Column(name = "IS_RETAIL", nullable = false) // should be not null
    private BigDecimal isRetail;

    @Column(name = "IS_VIP", length = 1, nullable = false)// should be not null
    private String isVip;

    @Column(name = "IS_ADMITTED", length = 1)
    private String isAdmitted;

    @Column(name = "IS_DISCHARGED", length = 1)
    private String isDischarged;

    @Column(name = "IS_ACCIDENTAL_CASE", length = 1, nullable = false)// should be not null
    private String isAccidentalCase;

    @Column(name = "IS_DEATH_CASE", length = 1, nullable = false)// should be not null
    private String isDeathCase;

    @Column(name = "IS_BILL_COMPLETE", columnDefinition = "BIT DEFAULT 0")
    private Boolean isBillComplete;

    @Column(name = "IS_IN_HOUSE_INVESTIGATION", length = 5)
    private String isInhouseInvestigation;

    @Column(name = "MEMBER_PLAN_ID", length = 50)
    private String memberPlanId;

    @Column(name = "PRODUCT_ID", length = 50)
    private String productId;

    @Column(name = "MEMBER_SCHEME_ID", length = 50)
    private String memberSchemeId;

    @Column(name = "CORPORATE_ID", length = 30)
    private String corporateId;

    @Column(name = "CORPORATE_Name")
    private String corporateName;

    @Column(name = "MEMBER_NO", length = 30, nullable = false)// should be not null
    private String memberNo;

    @Column(name = "INS_MEMBER_NO", length = 50)
    private String insMemberNo;

    @Column(name = "POLICY_CODE", length = 50, nullable = false)// should be not null
    private String policyCode;

    @Column(name = "EMPLOYEE_CODE", length = 50)
    private String employeeCode;

    @Column(name = "SFVB_RECEIVED")
    private Boolean sfvbReceived;

    @Column(name = "CERTIFICATE_NO", length = 30)
    private String certificateNo;

    @Column(name = "PROPOSER_NAME", length = 200, nullable = false)// should be not null
    private String proposerName;

    @Column(name = "POLICY_START_DATE", nullable = false)// should be not null
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime policyStartDate;

    @Column(name = "POLICY_EXPIRY_DATE", nullable = false)// should be not null
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime policyExpiryDate;

    @Column(name = "PRI_MEMBER_NAME", length = 200, nullable = false)// should be not null
    private String priMemberName;

    @Column(name = "PATIENT_NAME", length = 200, nullable = false)// should be not null
    private String patientName;

    @Column(name = "MEMBER_FED")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime memberFed;

    @Column(name = "MEMBER_DOB", nullable = false)// should be not null
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime memberDob;

    @Column(name = "MEMBER_AGE", precision = 18, scale = 2)
    private BigDecimal memberAge;

    @Column(name = "MEMBER_GENDER", nullable = false)// should be not null
    private String memberGender;

    @Column(name = "RELATION", length = 500, nullable = false)// should be not null
    private String relation;

    @Column(name = "SUM_INSURED", precision = 18, scale = 2, nullable = false, columnDefinition = "DECIMAL(18,2) DEFAULT 0")
// should be not null
    private BigDecimal sumInsured;

    @Column(name = "BONUS_SUM_INSURED", precision = 18, scale = 2, nullable = false, columnDefinition = "DECIMAL(18,2) DEFAULT 0")
// should be not null
    private BigDecimal bonusSumInsured;

    @Column(name = "MEMBER_MOBILE", length = 25)
    private String memberMobile;

    @Column(name = "MEMBER_EMAIL", length = 200)
    private String memberEmail;

    @Column(name = "MEMBER_PAN", length = 20)
    private String memberPan;

    @Column(name = "MEMBER_AADHAR_NO", length = 20)
    private String memberAadharNo;

    @Column(name = "MEMBER_ABHA_NO", length = 30)
    private String memberAbhaNo;

    @Column(name = "MEMBER_PAN_NO", length = 30)
    private String memberPanNo;

    @Column(name = "CLAIM_REF_NO", length = 30)
    private String claimRefNo;

    @Column(name = "ADMISSION_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime admissionDate;

    @Column(name = "DISCHARGE_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dischargeDate;

    @Column(name = "DISEASE_NAME", length = 4000)
    private String diseaseName;

    @Column(name = "FINAL_DIAGNOSIS", length = 4000)
    private String finalDiagnosis;

    @Column(name = "ICD_CODE_PRIMARY", length = 300)
    private String icdCodePrimary;

    @Column(name = "ICD_CODE_ALL", length = 300)
    private String icdCodeAll;

    @Column(name = "PROC_CODE_PRIMARY", length = 300)
    private String procCodePrimary;

    @Column(name = "PROC_CODE_ALL", length = 300)
    private String procCodeAll;

    @Column(name = "TREATMENT_TYPE", length = 20, nullable = false)// should be not null
    private String treatmentType;

    @Column(name = "TREATMENT_MODE", length = 25, nullable = false)// should be not null
    private String treatmentMode;

    @Column(name = "TYPE_OF_ADMISSION", length = 30, nullable = false)// should be not null
    private String typeOfAdmission;

    @Column(name = "INT_LINE_OF_TREATMENT", length = 4000)
    private String intLineOfTreatment;

    @Column(name = "FINAL_LINE_OF_TREATMENT", length = 4000)
    private String finalLineOfTreatment;

    @Column(name = "TPA_HOSPITAL_CODE", length = 30)
    private String tpaHospitalCode;

    @Column(name = "HOSPITAL_NAME", length = 400)
    private String hospitalName;

    @Column(name = "DP_REQUEST_AMOUNT", precision = 18, scale = 2)
    private BigDecimal dpRequestAmount;

    @Column(name = "INITIAL_APPROVAL_AMOUNT", precision = 18, scale = 2)
    private BigDecimal initialApprovalAmount;

    @Column(name = "DP_ENHANCE_REQ_AMOUNT", precision = 18, scale = 2)
    private BigDecimal dpEnhanceReqAmount;

    @Column(name = "DP_APPROVED_AMOUNT", precision = 18, scale = 2)
    private BigDecimal dpApprovedAmount;

    @Column(name = "DP_APPROVED_INSURER", precision = 18, scale = 2)
    private BigDecimal dpApprovedInsurer;

    @Column(name = "DP_APPROVE_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dpApproveTime;

    @Column(name = "DP_APPROVED_BY", length = 30)
    private String dpApprovedBy;

    @Column(name = "DP_APPROVE_REMARKS", length = 4000)
    private String dpApproveRemarks;

    @Column(name = "DISEASE_COMMENCEMENT_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime diseaseCommencementDate;

    @Column(name = "TOTAL_CLAIMED_AMOUNT", precision = 18, scale = 2)
    private BigDecimal totalClaimedAmount;

    @Column(name = "RESERVE_AMOUNT", precision = 18, scale = 2)
    private BigDecimal reserveAmount;

    @Column(name = "CLAIM_AMOUNT_ASSESSED", precision = 18, scale = 2)
    private BigDecimal claimAmountAssessed;

    @Column(name = "INSTALLMENT_DUE_ADJUSTED", precision = 18, scale = 2)
    private BigDecimal installmentDueAdjusted;

    @Column(name = "DEDUCTED_AMOUNT", precision = 18, scale = 2)
    private BigDecimal deductedAmount;

    @Column(name = "BUFFER_APPRV_AMOUNT", precision = 18, scale = 2)
    private BigDecimal bufferApprvAmount;

    @Column(name = "COPAY_PERCENT", precision = 18, scale = 2)
    private BigDecimal copayPercent;

    @Column(name = "COPAY_MEMBER_PART", precision = 18, scale = 2)
    private BigDecimal copayMemberPart;

    @Column(name = "HOSPITAL_COPAY_TYPE", length = 30)
    private String hospitalCopayType;

    @Column(name = "HOSPITAL_COPAY_PERCENT", precision = 18, scale = 2)
    private BigDecimal hospitalCopayPercent;

    @Column(name = "HOSPITAL_COPAY_AMOUNT", precision = 18, scale = 2)
    private BigDecimal hospitalCopayAmount;

    @Column(name = "DISCOUNT_AMOUNT", precision = 18, scale = 2)
    private BigDecimal discountAmount;

    @Column(name = "TRANSACTION_STATUS", length = 50)
    private String transactionStatus;

    @Column(name = "TRANSACTION_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime transactionTime;

    @Column(name = "TRANSACTION_REMARKS", length = 4000)
    private String transactionRemarks;

    @Column(name = "PAYMENT_APPROVE_STATUS", length = 20)
    private String paymentApproveStatus;

    @Column(name = "PAYMENT_APPROVE_REMARKS", length = 4000)
    private String paymentApproveRemarks;

    @Column(name = "PAYMENT_APPROVE_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime paymentApproveDate;

    @Column(name = "PAYMENT_APPROVED_BY", length = 30)
    private String paymentApprovedBy;

    @Column(name = "FINAL_PAYMENT_APPROVE_STATUS", length = 20)
    private String finalPaymentApproveStatus;

    @Column(name = "FINAL_PAYMENT_APPROVE_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime finalPaymentApproveTime;

    @Column(name = "FINAL_PAYMENT_APPROVE_BY", length = 30)
    private String finalPaymentApproveBy;

    @Column(name = "FINAL_PAYMENT_APPROVE_REMARKS", length = 4000)
    private String finalPaymentApproveRemarks;

    @Column(name = "PAYMENT_REQUEST_NO", length = 120)
    private String paymentRequestNo;

    @Column(name = "PAYMENT_REQUEST_DATE")
    private LocalDateTime paymentRequestDate;

    @Column(name = "NEFT_DOC_NA", length = 1)
    private String neftDocNa;

    @Column(name = "PAYEE_DETAILS", length = 250)
    private String payeeDetails;

    @Column(name = "BANK_NAME", length = 250)
    private String bankName;

    @Column(name = "BANK_STATE", length = 250)
    private String bankState;

    @Column(name = "BANK_BRANCH", length = 50)
    private String bankBranch;

    @Column(name = "IFSC_CODE", length = 80)
    private String ifscCode;

    @Column(name = "ACCOUNT_NO", length = 80)
    private String accountNo;

    @Column(name = "PAYMENT_FAVOUR_OF", length = 30)
    private String paymentFavourOf;

    @Column(name = "EFT_PROCESS_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime eftProcessDate;

    @Column(name = "EFT_AMOUNT", precision = 18, scale = 2)
    private BigDecimal eftAmount;

    @Column(name = "TDS_AMOUNT", precision = 18, scale = 2)
    private BigDecimal tdsAmount;

    @Column(name = "UTR_NO", length = 50)
    private String utrNo;

    @Column(name = "UTR_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime utrDate;

    @Column(name = "PREAUTH_RECEIVED_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime preauthReceivedTime;

    @Column(name = "DP_QUERY_RAISED_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dpQueryRaisedTime;

    @Column(name = "DP_QUERY_DETAILS", length = 4000)
    private String dpQueryDetails;

    @Column(name = "DP_QUERY_RESPONSE_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dpQueryResponseTime;

    @Column(name = "APPROVAL_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime approvalTime;

    @Column(name = "APPROVAL_REJECTION_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime approvalRejectionTime;

    @Column(name = "APPROVAL_CLOSE_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime approvalCloseTime;

    @Column(name = "DEFICIENCY_LETTER_REMARKS", length = 4000)
    private String deficiencyLetterRemarks;

    @Column(name = "DEFICIENCY_RAISED_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deficiencyRaisedDate;

    @Column(name = "FIRST_REMINDER_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime firstReminderDate;

    @Column(name = "SECOND_REMINDER_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime secondReminderDate;

    @Column(name = "FINAL_REMINDER_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime finalReminderDate;

    @Column(name = "CLOSED_ON")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime closedOn;

    @Column(name = "DEFICIENT_DOC_RECEIVE_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deficientDocReceiveDate;

    @Column(name = "REJECTION_APPROVE_STATUS", length = 30)
    private String rejectionApproveStatus;

    @Column(name = "REJECTION_REASON_CODE", length = 5000)
    private String rejectionReasonCode;

    @Column(name = "REJECTION_REASON", length = 5000)
    private String rejectionReason;

    @Column(name = "REJECTION_CLAUSE", length = 800)
    private String rejectionClause;

    @Column(name = "REJECTION_CLAUSE_CODE", length = 800)
    private String rejectionClauseCode;

    @Column(name = "REJECTION_REMARKS", length = 4000)
    private String rejectionRemarks;

    @Column(name = "REJECTION_TIME_INSURER")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime rejectionTimeInsurer;

    @Column(name = "REJECTION_BY_INSURER", length = 30)
    private String rejectionByInsurer;

    @Column(name = "FINAL_REJECTION_APPROVE_STATUS", length = 20)
    private String finalRejectionApproveStatus;

    @Column(name = "FINAL_REJECTION_APPROVE_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime finalRejectionApproveTime;

    @Column(name = "FINAL_REJECTION_APPROVE_BY", length = 30)
    private String finalRejectionApproveBy;

    @Column(name = "FINAL_REJECTION_APPROVE_REMARKS", length = 4000)
    private String finalRejectionApproveRemarks;

    @Column(name = "REJECTION_APPROVAL_REMARKS_INSURER", length = 4000)
    private String rejectionApprovalRemarksInsurer;

    @Column(name = "REJECTION_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime rejectionDate;

    @Column(name = "REOPEN_REQUEST_REAMRKS", length = 4000)
    private String reopenRequestRemarks;

    @Column(name = "REOPEN_REQUEST_REASON_CODE", length = 30)
    private String reopenRequestReasonCode;

    @Column(name = "REOPEN_REQUEST_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime reopenRequestDate;

    @Column(name = "REOPEN_REQUEST_BY", length = 30)
    private String reopenRequestBy;

    @Column(name = "REOPEN_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime reopenDate;

    @Column(name = "REOPEN_APPROVAL_REAMRKS", length = 4000)
    private String reopenApprovalRemarks;

    @Column(name = "INV_TYPE", length = 80)
    private String invType;

    @Column(name = "INV_REMARKS_FOR", length = 80)
    private String invRemarksFor;

    @Column(name = "INV_PICKUP_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime invPickupDate;

    @Column(name = "INV_RAISED_ON")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime invRaisedOn;

    @Column(name = "INV_RAISED_BY", length = 30)
    private String invRaisedBy;

    @Column(name = "INV_REPORT_SUBMIT_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime invReportSubmitDate;

    @Column(name = "INV_FINDINGS_STATUS", length = 50)
    private String invFindingsStatus;

    @Column(name = "INV_FINDINGS_REMARKS", length = 4000)
    private String invFindingsRemarks;

    @Column(name = "IS_LEGAL_RECEIVED", length = 5)
    private String isLegalReceived;

    @Column(name = "LEGAL_RECEIVED_FOR", length = 4000)
    private String legalReceivedFor;

    @Column(name = "LEGAL_RECEIVED_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime legalReceivedDate;

    @Column(name = "AWARD_RECEIVE_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime awardReceiveDate;

    @Column(name = "AWARD_OUTPUT", length = 10)
    private String awardOutput;

    @Column(name = "LEGAL_UPDATED_BY", length = 30)
    private String legalUpdatedBy;

    @Column(name = "LEGAL_UPDATED_ON")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime legalUpdatedOn;

    @Column(name = "MO_REMARKS", length = 4000)
    private String moRemarks;

    @Column(name = "MO_USER", length = 30)
    private String moUser;

    @Column(name = "MO_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime moTime;

    @Column(name = "CCM_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime ccmTime;

    @Column(name = "CCM_REMARKS", length = 4000)
    private String ccmRemarks;

    @Column(name = "CCM_REMARKS_UPDATED_BY", length = 30)
    private String ccmRemarksUpdatedBy;

    @Column(name = "MEMBER_ADD1", length = 300)
    private String memberAdd1;

    @Column(name = "MEMBER_ADD2", length = 300)
    private String memberAdd2;

    @Column(name = "MEMBER_PIN", length = 10)
    private String memberPin;

    @Column(name = "TYPE_CLAIM", length = 30)
    private String typeClaim;

    @Column(name = "PROCESSING_REMARKS", length = 4000)
    private String processingRemarks;

    @Column(name = "DOCTOR_CODE", length = 50)
    private String doctorCode;

    @Column(name = "DOCTOR_NAME", length = 300)
    private String doctorName;

    @Column(name = "AGENT_CODE", length = 80)
    private String agentCode;

    @Column(name = "BLOCKED_BY", length = 30)
    private String blockedBy;

    @Column(name = "IS_CLAIM_VERIFIRED", length = 1)
    private String isClaimVerifired;

    @Column(name = "VERIFIED_BY", length = 30)
    private String verifiedBy;

    @Column(name = "VERIFIED_ON")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime verifiedOn;

    @Column(name = "DELAY_INTIMATION_REASON", length = 300)
    private String delayIntimationReason;

    @Column(name = "DELAY_DOC_RECEIVED_REASON", length = 300)
    private String delayDocReceivedReason;

    @Column(name = "DELAY_I_RC", length = 80)
    private String delayIRc;

    @Column(name = "DELAY_S_RC", length = 80)
    private String delaySRc;

    @Column(name = "MDM_PARTY_ID", length = 40)
    private String mdmPartyId;

    @Column(name = "MDM_PARTY_ROLE_CODE", length = 40)
    private String mdmPartyRoleCode;

    @Column(name = "D_SOURCE", length = 30)
    private String dSource;

    @Column(name = "POLICY_TYPE", length = 30)
    private String policyType;

    @Column(name = "LETTER_CODE", length = 30)
    private String letterCode;

    @Column(name = "USER_ID", length = 100)
    private String userId;

    @Column(name = "FIR_NO", length = 100)
    private String firNo;

    @Column(name = "FIR_DATE", length = 100)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime firDate;

    @Column(name = "PROVIDER_STATUS")
    private String providerStatus;

    @Column(name = "ADMITTED_BY", length = 100)
    private String admittedBy;

    @Column(name = "DOCTOR", length = 100)
    private String doctor;

    @Column(name = "DOCTOR_REG", length = 100)
    private String doctorReg;

    @Column(name = "DIAGNOSIS", length = 100)
    private String diagnosis;

    @Column(name = "BILL_ENTRY_PICKED_BY", length = 100)
    private String billEntryPickedBy;

    @Column(name = "BILL_ENTRY_PICKED_BY_NAME", length = 100)
    private String billEntryPickedByName;

    @Column(name = "BILL_ENTRY_PICKED_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime billEntryPickedTime;

    @OneToMany(mappedBy = "claimId", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<InsAnnexureRoomDetailsEntity> roomTypeDtl;

    @Column(name = "CLAIM_STAGE", length = 100)
    private String claimStage;

    @Column(name = "CLAIM_STAGE_CODE", length = 100)
    private String claimStageCode;

    @Column(name = "INTERNAL_REMARKS", length = 250)
    private String internalRemarks;

    @Column(name = "EXTERNAL_REMARKS", length = 250)
    private String externalRemarks;

    @Column(name = "CLAIM_SPECIFIC_REMARKS", length = 250)
    private String claimSpecificRemarks;

    @Column(name = "COVERAGE_TYPE")
    private String coverageType;

    @Column(name = "DECEASE_DATE", length = 100)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deceaseDate;

}
