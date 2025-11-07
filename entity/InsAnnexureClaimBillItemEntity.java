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
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.DynamicInsert;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Author : Nirvay Bikram
 * Version : 1.0, 10 June 2025
 */

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "INS_ANNEXURE_CLAIM_BILL_ITEM")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@DynamicInsert
public class InsAnnexureClaimBillItemEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "CLAIM_BILL_ITEM_ID")
    private UUID claimBillItemId;

    // Many-to-One relationship with InsAnnexureClaimBillEntity
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CLAIM_BILL_ID", referencedColumnName = "CLAIM_BILL_ID", nullable = false)
    @JsonBackReference
    private InsAnnexureClaimBillEntity claimBill;

    @Column(name = "SERVICE_TYPE_L1")
    private String serviceTypeL1;

    @Column(name = "SERVICE_TYPE_L1_DESC")
    private String serviceTypeL1Desc;

    @Column(name = "SERVICE_TYPE_L2")
    private String serviceTypeL2;

    @Column(name = "SERVICE_TYPE_L2_DESC")
    private String serviceTypeL2Desc;

    @Column(name = "SERVICE_TYPE_L3")
    private String serviceTypeL3;

    @Column(name = "SERVICE_TYPE_L3_DESC")
    private String serviceTypeL3Desc;

    @Column(name = "DT_FROM_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dtFromDate;

    @Column(name = "DT_TO_DATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dtToDate;

    @Column(name = "NO_OF_DAYS_OR_ITEM_SYS", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal noOfDaysOrItemSys;

    @Column(name = "BILL_RATE", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal billRate;

    @Column(name = "BILL_AMOUNT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal billAmount;

    @Column(name = "BILL_DISCOUNT_PERCENTAGE", precision = 5, scale = 2, columnDefinition = "DECIMAL(5,2) DEFAULT 0")
    private BigDecimal billDiscountPercentage;

    @Column(name = "BILL_DISCOUNT_PERC_VALUE", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal billDiscountPercValue;

    @Column(name = "BILL_DISCOUNT_AMOUNT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal billDiscountAmount;

    @Column(name = "BILL_CURRENCY")
    private String billCurrency;

    @Column(name = "BILL_DED_AMOUNT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal billDedAmount;

    @Column(name = "NET_BILL_AMOUNT", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal netBillAmount;

    @Column(name = "BALANCE_SI", precision = 19, scale = 2, columnDefinition = "DECIMAL(19,2) DEFAULT 0")
    private BigDecimal balanceSi;


    @Column(name = "REMARKS")
    private String remarks;

    @Column(name = "ENTRY_TIME")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime entryTime;

    @Column(name = "ENTERED_BY")
    private String enteredBy;

    @Column(name = "BILL_IS_ACTIVE")
    private String billIsActive;
}
