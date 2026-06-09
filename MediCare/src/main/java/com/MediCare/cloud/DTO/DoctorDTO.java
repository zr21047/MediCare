package com.MediCare.cloud.DTO;

import lombok.Data;

@Data
public class DoctorDTO {
	private Long doctorId;

	private String doctorCode;

	private String firstName;

	private String lastName;

	private String specialization;

	private String phoneNumber;

	private String email;

	private String address;

	private String gender;

	private int experience;

	private double consultationFee;

}
