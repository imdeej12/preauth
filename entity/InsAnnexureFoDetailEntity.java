package com.eo2v2.services.claims.entity;

import java.io.Serializable;
import java.util.UUID;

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

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Author : nirvay
 * Version : 1.0, 26 May 2025
 */

@Entity
@Table(name = "INS_ANNEXURE_FO_DETAIL")
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class InsAnnexureFoDetailEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @Column(name = "FO_DETAIL_ID", nullable = false, unique = true)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID foDetailId;

    // ManyToOne: Each detail record belongs to one parent
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FO_ID", nullable = false)
    @JsonBackReference
    private InsAnnexureFoEntity insAnnexureFo;

    @Column(name = "DOC_ID", length = 50, nullable = false, unique = true)
    private String docId;

    @Column(name = "FOLDER_ID", length = 50)
    private String folderId;

    @Column(name = "DOC_PATH", length = 255)
    private String docPath;

    @Column(name = "DOC_URL", length = 255)
    private String docUrl;

    @Column(name = "FILE_TYPE", length = 100)
    private String fileType;
}