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
import java.util.UUID;

/**
 * Entity representing the configuration upload for insurance letter formats.
 * <p>
 * Schema:
 * <ul>
 *   <li>insurance (String, mandatory, 255) - Insurance company name</li>
 *   <li>letterType (String, mandatory, 255) - Letter type</li>
 *   <li>letterTypeCode (String, mandatory, 255) - Letter type code</li>
 *   <li>serviceType (String, optional, 255) - Service type</li>
 *   <li>corporateName (String, optional, 255) - Corporate name</li>
 *   <li>formatFile (String, mandatory, 255) - File name (only MS Word allowed)</li>
 * </ul>
 */
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "INS_ANNEXURE_LETTER_CONFIG_UPLOAD")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InsAnnexureLetterConfigUploadEntity extends HitpaBaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "LETTER_CONFIG_ID", nullable = false)
    private UUID letterConfigId;

    @Column(name = "INSURANCE")
    private String insurance;

    @Column(name = "LETTER_TYPE",  nullable = false)
    private String letterType;

    @Column(name = "LETTER_TYPE_CODE", nullable = false)
    private String letterTypeCode;

    @Column(name = "SERVICE_TYPE")
    private String serviceType;

    @Column(name = "SERVICE_TYPE_CODE")
    private String serviceTypeCode;

    @Column(name = "CORPORATE_NAME")
    private String corporateName;

    @Column(name = "CORPORATE_ID")
    private String corporateId;

    @Column(name = "INSURANCE_ID")
    private String insuranceId;

    @Column(name = "DOC_DMS_ID")
    private String docDmsId;

    @Column(name = "DOC_PATH")
    private String docPath;

    @Column(name = "DOC_URL")
    private String docUrl;

}
