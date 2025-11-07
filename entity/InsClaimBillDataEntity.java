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
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Author : Nirvay Bikram
 * Version : 1.0, 30 May 2025
 */

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "INS_CLAIM_BILL_DATA")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsClaimBillDataEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "CLAIM_BILL_DATA_ID", nullable = false, length = 9)
    private UUID claimBillDataId;

    @Column(name = "TPA_CLAIM_NO_EXT", length = 100)
    private String tpaClaimNoExt;

    @Column(name = "CONSULT_CHARGE_CLAIMED", precision = 9)
    private BigDecimal consultChargeClaimed;

    @Column(name = "CONSULT_CHARGE_PAYABLE", precision = 9)
    private BigDecimal consultChargePayable;

    @Column(name = "CONSULT_CHARGE_DEDUCTED", precision = 9)
    private BigDecimal consultChargeDeducted;

    @Column(name = "CONSULT_CHARGE_DEDUCTION_REMARKS", length = 3000)
    private String consultChargeDeductionRemarks;

    @Column(name = "MED_CHARGE_CLAIMED", precision = 9)
    private BigDecimal medChargeClaimed;

    @Column(name = "MED_CHARGE_PAYABLE", precision = 9)
    private BigDecimal medChargePayable;

    @Column(name = "MED_CHARGE_DEDUCTED", precision = 9)
    private BigDecimal medChargeDeducted;

    @Column(name = "MED_CHARGE_DEDUCTION_REMARKS", length = 3000)
    private String medChargeDeductionRemarks;

    @Column(name = "INV_CHARGE_CLAIMED", precision = 9)
    private BigDecimal invChargeClaimed;

    @Column(name = "INV_CHARGE_PAYABLE", precision = 9)
    private BigDecimal invChargePayable;

    @Column(name = "INV_CHARGE_DEDUCTED", precision = 9)
    private BigDecimal invChargeDeducted;

    @Column(name = "INV_CHARGE_DEDUCTION_REMARKS", length = 3000)
    private String invChargeDeductionRemarks;

    @Column(name = "NON_ICU_NO_DAYS", precision = 9)
    private BigDecimal nonIcuNoDays;

    @Column(name = "NON_ICU_CHARGE_CLAIMED", precision = 9)
    private BigDecimal nonIcuChargeClaimed;

    @Column(name = "NON_ICU_CHARGE_PAYABLE", precision = 9)
    private BigDecimal nonIcuChargePayable;

    @Column(name = "NON_ICU_CHARGE_DEDUCTED", precision = 9)
    private BigDecimal nonIcuChargeDeducted;

    @Column(name = "NON_ICU_CHARGE_DEDUCTION_REMARKS", length = 3000)
    private String nonIcuChargeDeductionRemarks;

    @Column(name = "ICU_NO_DAYS", precision = 9)
    private BigDecimal icuNoDays;

    @Column(name = "ICU_CHARGE_CLAIMED", precision = 9)
    private BigDecimal icuChargeClaimed;

    @Column(name = "ICU_CHARGE_PAYABLE", precision = 9)
    private BigDecimal icuChargePayable;

    @Column(name = "ICU_CHARGE_DEDUCTED", precision = 9)
    private BigDecimal icuChargeDeducted;

    @Column(name = "ICU_CHARGE_DEDUCTION_REMARKS", length = 3000)
    private String icuChargeDeductionRemarks;

    @Column(name = "OT_CHARGE_CLAIMED", precision = 9)
    private BigDecimal otChargeClaimed;

    @Column(name = "OT_CHARGE_PAYABLE", precision = 9)
    private BigDecimal otChargePayable;

    @Column(name = "OT_CHARGE_DEDUCTED", precision = 9)
    private BigDecimal otChargeDeducted;

    @Column(name = "OT_CHARGE_DEDUCTION_REMARKS", length = 3000)
    private String otChargeDeductionRemarks;

    @Column(name = "AMBULANCE_CHARGE_CLAIMED", precision = 9)
    private BigDecimal ambulanceChargeClaimed;

    @Column(name = "AMBULANCE_CHARGE_PAYABLE", precision = 9)
    private BigDecimal ambulanceChargePayable;

    @Column(name = "AMBULANCE_CHARGE_DEDUCTED", precision = 9)
    private BigDecimal ambulanceChargeDeducted;

    @Column(name = "AMBULANCE_CHARGE_DEDUCTION_REMARKS", length = 3000)
    private String ambulanceChargeDeductionRemarks;

    @Column(name = "MISC_CHARGE_CLAIMED", precision = 9)
    private BigDecimal miscChargeClaimed;

    @Column(name = "MISC_CHARGE_PAYABLE", precision = 9)
    private BigDecimal miscChargePayable;

    @Column(name = "MISC_CHARGE_DEDUCTED", precision = 9)
    private BigDecimal miscChargeDeducted;

    @Column(name = "MISC_CHARGE_DEDUCTION_REMARKS", length = 3000)
    private String miscChargeDeductionRemarks;

    @Column(name = "PACKAGE_CHARGE_CLAIMED", precision = 9)
    private BigDecimal packageChargeClaimed;

    @Column(name = "PACKAGE_CHARGE_PAYABLE", precision = 9)
    private BigDecimal packageChargePayable;

    @Column(name = "PACKAGE_CHARGE_DEDUCTED", precision = 9)
    private BigDecimal packageChargeDeducted;

    @Column(name = "PACKAGE_CHARGE_DEDUCTION_REMARKS", length = 3000)
    private String packageChargeDeductionRemarks;

    @Column(name = "TOTAL_CLAIMED", precision = 9)
    private BigDecimal totalClaimed;

    @Column(name = "TOTAL_PAYABLE", precision = 9)
    private BigDecimal totalPayable;

    @Column(name = "TOTAL_DEDUCTED", precision = 9)
    private BigDecimal totalDeducted;

    @Column(name = "TOTAL_DEDUCTION_REMARKS", length = 3000)
    private String totalDeductionRemarks;

    @Column(name = "DURING_CLAIMED", precision = 9)
    private BigDecimal duringClaimed;

    @Column(name = "DURING_PAYABLE", precision = 9)
    private BigDecimal duringPayable;

    @Column(name = "DURING_DEDUCTED", precision = 9)
    private BigDecimal duringDeducted;

    @Column(name = "DURING_DEDUCTION_REMARKS", length = 3000)
    private String duringDeductionRemarks;

    @Column(name = "PREHOSP_CLAIMED", precision = 9)
    private BigDecimal prehospClaimed;

    @Column(name = "PREHOSP_PAYABLE", precision = 9)
    private BigDecimal prehospPayable;

    @Column(name = "PREHOSP_DEDUCTED", precision = 9)
    private BigDecimal prehospDeducted;

    @Column(name = "PREHOSP_DEDUCTION_REMARKS", length = 3000)
    private String prehospDeductionRemarks;

    @Column(name = "POSTHOSP_CLAIMED", precision = 9)
    private BigDecimal posthospClaimed;

    @Column(name = "POSTHOSP_PAYABLE", precision = 9)
    private BigDecimal posthospPayable;

    @Column(name = "POSTHOSP_DEDUCTED", precision = 9)
    private BigDecimal posthospDeducted;

    @Column(name = "POSTHOSP_DEDUCTION_REMARKS", length = 3000)
    private String posthospDeductionRemarks;

    @Column(name = "APPLIEDCOPAY_TYPE", length = 30)
    private String appliedCopayType;

    @Column(name = "COPAY_AMT", precision = 9)
    private BigDecimal copayAmt;

    @Column(name = "DEDUCTIBLE_AMT", precision = 9)
    private BigDecimal deductibleAmt;

    @Column(name = "APPIED_PPNRATE_ID", length = 30)
    private String appiedPpnRateId;

    @Column(name = "IS_MIGRATED_DATA", length = 1)
    private String isMigratedData;

    @Column(name = "ENTRY_TIME")
    private LocalDateTime entryTime;

    @Column(name = "ENTERED_BY", length = 30)
    private String enteredBy;

    @Column(name = "user_id", length = 100)
    private String userId;
}
