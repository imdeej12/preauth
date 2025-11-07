package com.eo2v2.services.claims.entity;

import com.eo2v2.services.claims.entity.base.HitpaBaseEntity;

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

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

/**
 * Author : nirvay
 * Version : 1.0, 26 May 2025
 */

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "ins_annexure_formonedata")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnnexureFormOneDataEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @Column(name = "formid", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID formId;

    @Column(name = "tpa_or_insurance_name", length = 255)
    private String tpaOrInsuranceName;

    @NotNull
    @Column(name = "dms_id")
    private String dmsId;

    @Column(name = "toll_free_phone_number", length = 50)
    private String tollFreePhoneNumber;

    @Column(name = "toll_free_fax", length = 50)
    private String tollFreeFax;

    @Column(name = "hospital_name")
    private String hospitalName;

    @Column(name = "hospital_address", length = 500)
    private String hospitalAddress;

    @Column(name = "rohini_id", length = 100)
    private String rohiniId;

    @Column(name = "tpa_claim_no_ext", length = 100)
    private String tpaClaimNoExt;

    @Column(name = "hospital_email_id")
    private String hospitalEmailId;

    @Column(name = "patient_name")
    private String patientName;

    @Column(name = "gender", length = 50)
    private String gender;

    @Column(name = "age")
    private Integer age;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "contact_number", length = 50)
    private String contactNumber;

    @Column(name = "attending_relative_contact_number", length = 50)
    private String attendingRelativeContactNumber;

    @Column(name = "insured_card_id_number", length = 100)
    private String insuredCardIdNumber;

    @Column(name = "policy_number_or_corporate_name")
    private String policyNumberOrCorporateName;

    @Column(name = "employee_id", length = 100)
    private String employeeId;

    @Column(name = "has_other_insurance", length = 10)
    private String hasOtherInsurance;

    @Column(name = "other_insurance_company_name")
    private String otherInsuranceCompanyName;

    @Column(name = "other_insurance_details", length = 500)
    private String otherInsuranceDetails;

    @Column(name = "has_family_physician", length = 10)
    private String hasFamilyPhysician;

    @Column(name = "family_physician_name")
    private String familyPhysicianName;

    @Column(name = "family_physician_contact_number", length = 50)
    private String familyPhysicianContactNumber;

    @Column(name = "insured_current_address", length = 500)
    private String insuredCurrentAddress;

    @Column(name = "insured_occupation")
    private String insuredOccupation;

    @Column(name = "treating_doctor_name")
    private String treatingDoctorName;

    @Column(name = "hospital_seal")
    private String hospitalSeal;

    @Column(name = "patient_name_and_sign")
    private String patientNameAndSign;

    @Column(name = "treating_doctor_contact_number", length = 50)
    private String treatingDoctorContactNumber;

    @Column(name = "nature_of_illness", length = 500)
    private String natureOfIllness;

    @Column(name = "critical_findings", length = 500)
    private String criticalFindings;

    @Column(name = "ailment_duration_days")
    private Integer ailmentDurationDays;

    @Column(name = "first_consultation_date")
    private LocalDate firstConsultationDate;

    @Column(name = "past_history_of_ailment", length = 500)
    private String pastHistoryOfAilment;

    @Column(name = "provisional_diagnosis", length = 500)
    private String provisionalDiagnosis;

    @Column(name = "icd10_code", length = 50)
    private String icd10Code;

    @Column(name = "proposed_treatment", length = 500)
    private String proposedTreatment;

    @Column(name = "medical_management", length = 500)
    private String medicalManagement;

    @Column(name = "surgical_management", length = 500)
    private String surgicalManagement;

    @Column(name = "intensive_care")
    private String intensiveCare;

    @Column(name = "investigation_required")
    private String investigationRequired;

    @Column(name = "non_allopathic_treatment")
    private String nonAllopathicTreatment;

    @Column(name = "investigation_or_medical_details", length = 500)
    private String investigationOrMedicalDetails;

    @Column(name = "drug_administration_route")
    private String drugAdministrationRoute;

    @Column(name = "surgery_name")
    private String surgeryName;

    @Column(name = "icd10_pcs_code", length = 50)
    private String icd10PcsCode;

    @Column(name = "other_treatment_details", length = 500)
    private String otherTreatmentDetails;

    @Column(name = "injury_cause", length = 500)
    private String injuryCause;

    @Column(name = "is_accident_related")
    private Boolean isAccidentRelated;

    @Column(name = "is_rta")
    private Boolean isRta;

    @Column(name = "accident_date")
    private LocalDate accidentDate;

    @Column(name = "accident_reported_to")
    private String accidentReportedTo;

    @Column(name = "fir_number", length = 100)
    private String firNumber;

    @Column(name = "is_substance_abuse_related")
    private Boolean isSubstanceAbuseRelated;

    @Column(name = "is_substance_test_details")
    private Boolean isSubstanceTestDetails;

    @Column(name = "is_maternity_case")
    private Boolean isMaternityCase;

    @Column(name = "expected_delivery_date")
    private LocalDate expectedDeliveryDate;

    @Column(name = "admission_date")
    private LocalDate admissionDate;

    @Column(name = "admission_time")
    private LocalTime admissionTime;

    @Column(name = "hospitalization_type", length = 50)
    private String hospitalizationType;

    @Column(name = "is_past_chronic_illness")
    private Boolean isPastChronicIllness;

    @Column(name = "past_chronic_illness_diabetes", length = 50)
    private String pastChronicIllnessDiabetes;

    @Column(name = "past_chronic_illness_heart_disease", length = 50)
    private String pastChronicIllnessHeartDisease;

    @Column(name = "past_chronic_illness_hypertension", length = 50)
    private String pastChronicIllnessHypertension;

    @Column(name = "past_chronic_illness_hyperlipidemia", length = 50)
    private String pastChronicIllnessHyperlipidemia;

    @Column(name = "past_chronic_illness_osteoarthritis", length = 50)
    private String pastChronicIllnessOsteoarthritis;

    @Column(name = "past_chronic_illness_asthma_or_copd_or_bronchitis", length = 50)
    private String pastChronicIllnessAsthmaOrCopdOrBronchitis;

    @Column(name = "past_chronic_illness_cancer", length = 50)
    private String pastChronicIllnessCancer;

    @Column(name = "past_chronic_illness_alcohol_or_drug_abuse", length = 50)
    private String pastChronicIllnessAlcoholOrDrugAbuse;

    @Column(name = "past_chronic_illness_hiv_or_std", length = 50)
    private String pastChronicIllnessHivOrStd;

    @Column(name = "past_chronic_illness_other_ailment_details")
    private String pastChronicIllnessOtherAilmentDetails;

    @Column(name = "expected_hospital_stay_days")
    private Integer expectedHospitalStayDays;

    @Column(name = "expected_icu_days")
    private Integer expectedIcuDays;

    @Column(name = "room_type", length = 100)
    private String roomType;

    @Column(name = "daily_room_rate", precision = 18, scale = 2)
    private BigDecimal dailyRoomRate;

    @Column(name = "expected_investigation_cost", precision = 18, scale = 2)
    private BigDecimal expectedInvestigationCost;

    @Column(name = "icu_charges", precision = 18, scale = 2)
    private BigDecimal icuCharges;

    @Column(name = "operation_theatre_charges", precision = 18, scale = 2)
    private BigDecimal operationTheatreCharges;

    @Column(name = "professional_fees", precision = 18, scale = 2)
    private BigDecimal professionalFees;

    @Column(name = "medicines_and_implants_cost", precision = 18, scale = 2)
    private BigDecimal medicinesAndImplantsCost;

    @Column(name = "other_hospital_expenses", precision = 18, scale = 2)
    private BigDecimal otherHospitalExpenses;

    @Column(name = "package_charges_if_any", precision = 18, scale = 2)
    private BigDecimal packageChargesIfAny;

    @Column(name = "total_expected_cost", precision = 18, scale = 2)
    private BigDecimal totalExpectedCost;

    @Column(name = "treating_doctor_qualification")
    private String treatingDoctorQualification;

    @Column(name = "treating_doctor_registration_number", length = 100)
    private String treatingDoctorRegistrationNumber;

    @Column(name = "insured_or_patient_name")
    private String insuredOrPatientName;

    @Column(name = "insured_contact_number", length = 50)
    private String insuredContactNumber;

    @Column(name = "insured_email_id")
    private String insuredEmailId;

    @Column(name = "insured_signature")
    private String insuredSignature;

    @Column(name = "declaration_date")
    private LocalDate declarationDate;

    @Column(name = "declaration_time")
    private LocalTime declarationTime;

    @Column(name = "hospital_seal_for_hospital_declaration")
    private String hospitalSealForHospitalDeclaration;

    @Column(name = "hospital_declaration_date")
    private LocalDate hospitalDeclarationDate;

    @Column(name = "hospital_declaration_time")
    private LocalTime hospitalDeclarationTime;

    @Column(name = "hospital_doctor_signature")
    private String hospitalDoctorSignature;

    @Column(name = "user_id", length = 100)
    private String userId;

    @Column(name = "draft_flag")
    private Boolean draftFlag;

    @Column(name = "inward_no", nullable = false)
    private String inwardNo;
}
