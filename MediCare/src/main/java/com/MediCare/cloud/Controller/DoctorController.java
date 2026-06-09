package com.MediCare.cloud.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.MediCare.cloud.DTO.DoctorDTO;
import com.MediCare.cloud.Pojos.Doctor;
import com.MediCare.cloud.Repo.DocterRepo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class DoctorController {

	@Autowired
	private DocterRepo docterRepo;

	@PostMapping("/docterRegistration")
	public ResponseEntity<String> patientRegistration(@RequestBody Doctor doctor) {
		try {
			System.out.println("HIT API-- ");
			docterRepo.save(doctor);
			return new ResponseEntity<>("Doctor registered successfully", HttpStatus.OK);
		} catch (Exception e) {
			System.out.println(e);
			return new ResponseEntity<>("Error in doctor registration", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getAllDoctors")
	public ResponseEntity<List<Doctor>> showDoctorsDeatils() {

		try {
			System.out.println("HIT API-- ");
			List<Doctor> list = docterRepo.getAllDoctors();
			return new ResponseEntity<>(list, HttpStatus.OK);
		} catch (Exception e) {
			System.out.println(e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getDoctorDetailsBySpecialization/{specialization}")
	public ResponseEntity<List<DoctorDTO>> getDoctorDeatils(@PathVariable String specialization) {
		try {
			System.out.println("HIT --API ");
			List<Doctor> doctors = docterRepo.findBySpecialization(specialization);
			List<DoctorDTO> dtoList = new ArrayList<DoctorDTO>();
			for (Doctor doc : doctors) {
				DoctorDTO dto = new DoctorDTO();
				dto.setFirstName(doc.getFirstName());
				dto.setLastName(doc.getLastName());
				dto.setExperience(doc.getExperience());
				dto.setDoctorCode(doc.getDoctorCode());
				dto.setGender(doc.getGender());
				dtoList.add(dto);
			}
			return new ResponseEntity<List<DoctorDTO>>(dtoList, HttpStatus.OK);

		} catch (Exception e) {
			System.out.println(e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@GetMapping("/getDocterDetailsBySpecializationAndExperience")
	public ResponseEntity<List<DoctorDTO>> getDocterDetails(@RequestParam(required = false) String specialization,
			@RequestParam(required = false) Integer experience) {
		try {

			List<Doctor> list = docterRepo.getDoctorDetailsByFilters(specialization, experience);
			List<DoctorDTO> finalList = new ArrayList<>();
			for (Doctor doc : list) {
				DoctorDTO dto = new DoctorDTO();
				dto.setFirstName(doc.getFirstName());
				dto.setExperience(doc.getExperience());
				dto.setConsultationFee(doc.getConsultationFee());
				dto.setSpecialization(doc.getSpecialization());
				finalList.add(dto);
			}

			return new ResponseEntity<List<DoctorDTO>>(finalList, HttpStatus.OK);
		} catch (Exception e) {
			System.out.println(e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

}
