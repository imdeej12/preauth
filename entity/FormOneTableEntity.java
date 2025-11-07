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

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

/**
 * Author : Nirvay Bikram
 * Version : 1.0, 27 August 2025
 */

@Entity
@Table(name = "FORM_ONE_TABLE")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormOneTableEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "table_id", length = 50, nullable = false)
    private Long tableId;

    @Column(name = "table_data", columnDefinition = "TEXT")
    private String tableData; // Store as JSON/text

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    private FormOneDigitizationEntity formOneDigitization;
}
