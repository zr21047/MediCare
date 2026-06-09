package com.MediCare.cloud.DTO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PatientDTO {

	 private Long patientId;

	    private String patientCode;

	    @NotEmpty(message = "First name is required.")
	    @Size(max = 50, message = "First name can't exceed 50 characters.")
	    private String firstName;

	    @NotEmpty(message = "Last name is required.")
	    @Size(max = 50, message = "Last name can't exceed 50 characters.")
	    private String lastName;

	    @NotNull(message = "Gender is required.")
	    private String gender;

	    @NotEmpty(message = "Phone number is required.")
	    @Size(max = 15, message = "Phone number can't exceed 15 characters.")
	    private String phoneNumber;

	    @Email(message = "Please provide a valid email address.")
	    @NotEmpty(message = "Email is required.")
	    private String email;

	    @NotEmpty(message = "Address is required.")
	    private String address;

	    @NotEmpty(message = "Emergency contact name is required.")
	    private String emergencyContactName;

	    private String relationWithEmergencyPerson;

	    @NotEmpty(message = "Emergency contact phone is required.")
	    private String emergencyContactNumber;

	    @NotNull(message = "Blood group is required.")
	    private String bloodGroup;

	    @NotNull(message = "Registration date is required.")
	    private LocalDate registrationDate;

	    private boolean insurence;

	    // Insurance Policies

	    private double hospitalBill;

	    private double finalAmount;

	    private String typeofRoom;

	    // Instead of sending full Doctor object
	    private Long doctorId;
	    private String doctorName;

	    private String foodPreferences;

	    private String medication;

	    private double medicationCharges;

	    private double roomServiceCharges;

	    private double totalDoctorCharges;

	    private String admissionType;

	    private String admissionFee;

	    private String admittedDepartment;

	    private String paymentStatus;

	    private String paymentMethod;

	    private LocalDateTime dischargeDate;

	    private String dischargeSummary;

	    private boolean gatePass;
}
