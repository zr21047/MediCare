package com.MediCare.cloud.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MediCare.cloud.Pojos.Patient;

public interface PatientRepo extends JpaRepository<Patient, Long>{

}
