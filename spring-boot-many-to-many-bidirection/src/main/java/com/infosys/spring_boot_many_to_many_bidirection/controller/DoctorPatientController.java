package com.infosys.spring_boot_many_to_many_bidirection.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_many_to_many_bidirection.dao.DoctorPatientDao;
import com.infosys.spring_boot_many_to_many_bidirection.entity.Doctor;
import com.infosys.spring_boot_many_to_many_bidirection.entity.Patient;

@RestController

public class DoctorPatientController {

	@Autowired
	DoctorPatientDao dao;
	
	//save doctor employee controller
	@PostMapping(name="/saveDoctorPatient")
	public List<Doctor> saveDoctorPatientController(@RequestBody List<Doctor> doctors){
		return dao.saveDoctorPatientDao(doctors);
	}
	
	
	//
	@PostMapping(name="/saveDoctorAssociatePatient/{pid}")
	public Doctor saveDoctorPatientController(@RequestBody Doctor doctor,@PathVariable(name="pid") Integer pid){
		return dao.saveDoccortAssociatePatientDao(doctor, pid);
	}
	
	
	
	
	
}
