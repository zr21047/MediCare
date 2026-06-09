package com.MediCare.cloud.Pojos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "Patient")
public class Patient {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "patientId", updatable = false, nullable = false)
	private Long patientId;
	
	@Column(name = "patient_Code", unique = true)
	private String patientCode;

	@NotEmpty(message = "First name is required.")
	@Size(max = 50, message = "First name can't exceed 50 characters.")
	@Column(name = "firstName", nullable = false)
	private String firstName;

	@NotEmpty(message = "Last name is required.")
	@Size(max = 50, message = "Last name can't exceed 50 characters.")
	@Column(name = "lastName", nullable = false)
	private String lastName;

	@NotNull(message = "Gender is required.")
	@Column(name = "gender", nullable = false)
	private String gender;

	@NotEmpty(message = "Phone number is required.")
	@Size(max = 15, message = "Phone number can't exceed 15 characters.")
	@Column(name = "phoneNumber", nullable = false)
	private String phoneNumber;

	@Email(message = "Please provide a valid email address.")
	@NotEmpty(message = "Email is required.")
	@Column(name = "email", nullable = false, unique = true)
	private String email;

	@NotEmpty(message = "Address is required.")
	@Column(name = "address", nullable = false)
	private String address;

	@NotEmpty(message = "Emergency contact name is required.")
	@Column(name = "emergencyContactName", nullable = false)
	private String emergencyContactName;

	@Column(name = "relationWithEmergencyPerson", nullable = false)
	private String relationWithEmergencyPerson;

	@NotEmpty(message = "Emergency contact phone is required.")
	@Column(name = "emergencyContactNumber", nullable = false)
	private String emergencyContactNumber;

	@NotNull(message = "Blood group is required.")
	@Column(name = "bloodGroup", nullable = false)
	private String bloodGroup;

	@NotNull(message = "Registration date is required.")
	@Column(name = "registrationDate", nullable = false, updatable = false)
	private LocalDate registrationDate;
	
	@Column(name = "insurence", nullable = true)
	private boolean insurence;

	@OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
	private List<InsurancePolicy> insurancePolicies;

	@Column(name = "hospital_Bill", nullable = true)
	private double hospitalBill;

	@Column(name = "finalAmount", nullable = true)
	private double finalAmount;

	@Column(name = "typeofRoom", nullable = true)
	private String typeofRoom;

	@ManyToOne
	@JoinColumn(name = "doctor_id", nullable = false) // This column holds the reference to the doctor
	private Doctor doctor; // Each patient has one doctor

	@Column(name = "foodPreferences")
	private String foodPreferences;

	@Column(name = "medication", nullable = true)
	private String medication;

	@Column(name = "medicationCharges", nullable = true)
	private double medicationCharges;

//	@OneToMany
//	private double foodcharges;

	@Column(name = "roomServiceCharges", nullable = true)
	private double roomServiceCharges;

	@Column(name = "totalDoctorCharges", nullable = true)
	private double totalDoctorCharges;

	@Column(name = "admissionType", nullable = true)
	private String admissionType;

	@Column(name = "admissionFee", nullable = false)
	private String admissionFee;
	
	@Column(name = "admittedDepartment", nullable = false)
	private String admittedDepartment;

	@Column(name = "paymentStatus", nullable = false)
	private String paymentStatus;

	@Column(name = "paymentMethod")
	private String paymentMethod;

	@Column(name = "dischargeDate")
	private LocalDateTime dischargeDate;

	@Column(name = "dischargeSummary")
	private String dischargeSummary;

	@Column(name = "gatePass")
	private boolean gatePass;
	

}
