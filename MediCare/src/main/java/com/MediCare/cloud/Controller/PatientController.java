package com.MediCare.cloud.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.MediCare.cloud.Pojos.Patient;
import com.MediCare.cloud.Repo.PatientRepo;

@RestController
public class PatientController {

	@Autowired
	private PatientRepo patientRepo;

	@PostMapping("/patientRegistration")
	public ResponseEntity<String> patientRegistration(@RequestBody Patient patient) {
		try {
			System.out.println("HIT API-- ");
			patientRepo.save(patient);
			return new ResponseEntity<>("Patient registered successfully", HttpStatus.CREATED);
		} catch (Exception e) {
			System.out.println(e);
			return new ResponseEntity<>("Error in patient registration", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
