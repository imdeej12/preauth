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

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "INS_ANNEXURE_DEFICIENT_DOC")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsAnnexureDefDocEntity extends HitpaBaseEntity implements Serializable{

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "ANNEX_DEF_DOC_ID")
	private UUID annexDefDocId;

	@Column(name = "INSURER_CLAIM_NO", length = 100)
	private String insurerClaimNoExt;

	@Column(name = "DEF_DOC_FOR", length = 10)
	private String defDocFor;

	@Column(name = "DEF_DOC", length = 3000)
	private String defDoc;

	@Column(name = "DEF_DOC_REMARKS", length = 1000)
	private String defDocRemarks;

}
