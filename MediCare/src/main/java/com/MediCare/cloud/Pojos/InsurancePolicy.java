package com.MediCare.cloud.Pojos;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "InsurancePolicy")
public class InsurancePolicy {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "policyId", updatable = false, nullable = false)
	private Long policyId;

	@ManyToOne
	@JoinColumn(name = "patientId", nullable = false) // This is the foreign key
	private Patient patient;

	@Column(name = "insuranceCompany")
	private String insuranceCompany;

	@Column(name = "insuranceId")
	private String insuranceId;

	@Column(name = "claimAmount")
	private Double claimAmount;

	@Column(name = "policyExpirationDate")
	private LocalDateTime policyExpirationDate;

	@Column(name = "coverageDetails")
	private String coverageDetails;

}
