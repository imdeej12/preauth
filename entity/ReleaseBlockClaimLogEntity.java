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
import java.util.UUID;

import com.eo2v2.services.claims.entity.base.HitpaBaseEntity;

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
 * Author : MD Dilshad Alam Version : 1.0, 24-Jul-2025
 */

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@Table(name = "RELEASE_BLOCK_CLAIM_LOG")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReleaseBlockClaimLogEntity extends HitpaBaseEntity implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "RELEASE_LOG_ID")
	private UUID releaseLogId;

	@Column(name = "USERS")
	private String users;

	@Column(name = "USER_HITPA_LOCATION")
	private String userHitpaLocation;

	@Column(name = "UHID_NO")
	private String UhidNo;

	@Column(name = "CLAIM_NO", length = 100)
	private String claimNo;

	@Column(name = "CORPORATE_NAME")
	private String corporateName;

	@Column(name = "EMP_NUMBER")
	private String empNumber;

	@Column(name = "POLICY_NO")
	private String policyNo;

	@Column(name = "BLOCK_REMOVED_REMARKS")
	private String blockRemovedRemarks;

	@Column(name = "MODULE_STATUS")
	private String moduleStatus;

	@Column(name = "BLOCK_FROM")
	private String blockFrom;

}
