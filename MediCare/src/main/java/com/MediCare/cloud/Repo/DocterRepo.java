package com.MediCare.cloud.Repo;

import java.util.List;

import javax.print.Doc;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.MediCare.cloud.Pojos.Doctor;

public interface DocterRepo extends JpaRepository<Doctor,Long> {
	
	@Query("Select d from Doctor d")
	public List<Doctor> getAllDoctors();
	
	public List<Doctor> findBySpecialization(String specialization);
	
	@Query(value="select * from doctor where(:specialization IS NULL or specialization=:specialization) AND (:experience IS NULL or experience=:experience)",nativeQuery = true)
	public List<Doctor> getDoctorDetailsByFilters(@Param("specialization") String specialization, @Param("experience") Integer experience);

}
