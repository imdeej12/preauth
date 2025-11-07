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
import java.util.List;

/**
 * Author : Nirvay Bikram
 * Version : 1.0, 27 August 2025
 */

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "FORM_ONE_DIGITIZATION")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormOneDigitizationEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @Column(name = "task_id", length = 100, nullable = false)
    private String taskId;

    @Column(name = "folder_id", length = 100, nullable = false, unique = true)
    private String folderId;

    @Column(name = "doc_id", length = 100, nullable = false, unique = true)
    private String docId;

    @OneToMany(mappedBy = "formOneDigitization", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<FormOneLabelEntity> labels;

    @OneToMany(mappedBy = "formOneDigitization", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<FormOneTableEntity> tables;

    @Column(name = "IS_DIGITIZE")
    private Boolean isDigitize;
}
