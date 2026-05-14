package com.infosys.spring_boot_many_to_many_bidirection.dao;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.infosys.spring_boot_many_to_many_bidirection.entity.Doctor;
import com.infosys.spring_boot_many_to_many_bidirection.entity.Patient;
import com.infosys.spring_boot_many_to_many_bidirection.repository.DoctorRepository;
import com.infosys.spring_boot_many_to_many_bidirection.repository.PatientRepository;


public class DoctorPatientDao {

	@Autowired
	private DoctorRepository doctorRepository;
	@Autowired
	private PatientRepository patientRepository;
	
	// save doctors patients
	
	public List<Doctor> saveDoctorPatientDao(List<Doctor> doctors){
		
		return doctorRepository.saveAll(doctors);
	}
	
	// save new doctor but associate with old patient and also with updated desease
	public Doctor saveDoccortAssociatePatientDao(Doctor doctor,Integer pid) {
		Optional<Patient> optional=patientRepository.findById(pid);
		
		if(optional.isPresent()) {
			Patient patient=optional.get();
		
			doctor.setPatients(Arrays.asList(patient));
			doctorRepository.save(doctor);
			return doctor;
			
		}
		else {
			return null;
		}
	}
	
	
}
