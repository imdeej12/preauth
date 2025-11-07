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
import java.util.List;
import java.util.UUID;

import com.eo2v2.services.claims.entity.base.HitpaBaseEntity;
import com.eo2v2.services.claims.util.enums.ModuleDocumentType;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Author : MD Dilshad Alam
 * Version : 1.0, 26-Jun-2025
 */

@Entity
@Table(name = "ins_annexure_Deficient_Document")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
public class DeficientDocumentEntity extends HitpaBaseEntity implements Serializable {

	    @Id
	    @GeneratedValue(strategy = GenerationType.AUTO)
	    @Column(name = "Def_DocId", nullable = false, unique = true)
	    private UUID defDocId;

	    @Column(name = "claim_id", nullable = false)
	    private String claimId;

	    @Column(name = "doc_for", nullable = false)
	    private String docFor;

	    @Column(name = "txn_no", nullable = false, unique = true)
	    private UUID txnNo;
	    
	    @Column(name ="Module_DocType")
	    @Enumerated(EnumType.STRING)
	    private ModuleDocumentType moduleDocType; //BILL_ENTRY OR MEDICAL_AUTHERIZATION

	    @OneToMany(mappedBy = "deficientDocument", cascade = CascadeType.ALL, orphanRemoval = true)
		@JsonManagedReference
	    private List<DeficientDocumentDetailEntity> details;
}
