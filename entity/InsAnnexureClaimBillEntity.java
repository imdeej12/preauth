/**
 *
 */
package com.eo2v2.services.claims.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.eo2v2.services.claims.entity.base.HitpaBaseEntity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DynamicInsert;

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

/**
 * Author : shishupal Version : 1.0, 29-May-2025
 */

@Entity
@Table(name = "INS_ANNEXURE_CLAIM_BILL")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
@DynamicInsert
public class InsAnnexureClaimBillEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "CLAIM_BILL_ID", updatable = false, nullable = false)
    private UUID claimBillId; // Auto Incremental ID

    @Column(name = "CLAIM_ID")
    private String claimId; // Claim ID from ins_annexure_claim

    @Column(name = "TPA_CLAIM_NO_EXT", length = 100)
    private String tpaClaimNoExt; // From ins_annexure_claim

    @Column(name = "DOC_REFERENCE_NO")
    private String docReferenceNo; // Last Doc Ref No from Claim table

    @Column(name = "BILL_NO")
    private String billNo;

    @Column(name = "BILL_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime billDate;

    @Column(name = "IPD_NO")
    private String ipdNo;

    @Column(name = "HOSPITAL_UHID_NUM")
    private String hospitalUhidNum;

    @Column(name = "TOTAL_BILL_AMOUNT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal totalBillAmount;

    @Column(name = "AMOUNT_CLAIMED", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal amountClaimed;

    @Column(name = "AMOUNT_DEDUCTED", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal amountDeducted;

    @Column(name = "TOTAL_DISCOUNT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal totalDiscount;

    @Column(name = "SPECIAL_DISCOUNT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal specialDiscount;

    @Column(name = "PAID_BY_PATIENT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal paidByPatient;

    @Column(name = "SECURITY_DEPOSIT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal securityDeposit;

    @Column(name = "ADMISSIBLE_AMOUNT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal admissibleAmount;

    @Column(name = "CO_PAY_PERCENTAGE", precision = 5, scale = 2, columnDefinition = "DECIMAL(5,2) DEFAULT 0")
    private BigDecimal coPayPercentage;

    @Column(name = "CO_PAY_AMOUNT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal coPayAmount;

    @Column(name = "BALANCE_SI", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal balanceSi;

    @Column(name = "NET_AMOUNT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal netAmount;

    @Column(name = "PROVISIONING_AMOUNT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal provisioningAmount;

    @Column(name = "ENTRY_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime entryTime; // Picked Time

    @Column(name = "ENTERED_BY")
    private String enteredBy; // Bill Entry Picked By

    @Column(name = "BILL_IS_ACTIVE")
    private String billIsActive;

    // One-to-Many relationship with InsAnnexureClaimBillItemEntity
    @OneToMany(mappedBy = "claimBill", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<InsAnnexureClaimBillItemEntity> billItemDetails;

}
