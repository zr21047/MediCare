package com.MediCare.cloud.Pojos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Doctor")
public class Doctor {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doctorId;

	@Column(name = "doctor_code", unique = true)
	private String doctorCode;
	
	@Column(name = "firstName", nullable = false)
	private String firstName; // First name

	@Column(name = "lastName", nullable = false)
	private String lastName; // Last name

	@Column(name = "specialization", nullable = false)
	private String specialization; // Area of expertise (e.g., Cardiologist, Neurologist)

	@Column(name = "phoneNumber", nullable = false)
	private String phoneNumber; // Contact phone number

	@Column(name = "email", nullable = false, unique = true)
	private String email; // Contact email

	@Column(name = "address", nullable = false)
	private String address; // Physical address

	@Column(name = "gender", nullable = false)
	private String gender; // Gender

	@Column(name = "experience", nullable = false)
	private int experience; // Number of years of experience

	@Column(name = "consultationFee", nullable = false)
	private double consultationFee; // Fee for consultation
	
	@OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Patient> patients;
}
