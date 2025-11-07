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
 * Author : Md Mujtoba
 * Version : 1.0, 6-August-2025
 */

@Entity
@Table(name = "ins_annexure_claim_inward_dnf")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
public class InsClaimInwardDnfEntity extends HitpaBaseEntity implements Serializable {

	    @Id
	    @GeneratedValue(strategy = GenerationType.AUTO)
	    @Column(name = "cliam_inword_dnf_id", nullable = false, unique = true)
	    private UUID claimInwardDnfId;

	    @Column(name = "inward_no", length = 255)
	    private String inwardNo;

	    @Column(name = "dnf_send_to", length = 255)
	    private String dnfSendTo;

	    @Column(name = "dnf_send_date_time")
	    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	    private LocalDateTime dnfSendDateTime;

	    @Column(name = "dnf_remarks", length = 2000)
	    private String dnfRemarks;

	    @Column(name = "dnf_status", length = 255)
	    private String dnfStatus;

	    @Column(name = "dnf_received_date_time")
	    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	    private LocalDateTime dnfReceivedDateTime;

	    @Column(name = "dnf_remarks_received", length = 2000)
	    private String dnfRemarksReceived;
	    
	    @Column(name="validate_category")
	    private String validateCategory;
}
