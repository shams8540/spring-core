package com.infosys.spring_boot_one_to_many_bidirection.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_one_to_many_bidirection.dao.StudentSubjectTrainerDao;
import com.infosys.spring_boot_one_to_many_bidirection.entity.Subject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class StudentSubjectTrainerController {

	@Autowired
	StudentSubjectTrainerDao dao;
	
	//
	
	@PostMapping(value="/saveTrainerStudentSubject")
	public Subject saveTrainerStudentSubjectController(@RequestBody Subject subject) {
		return dao.saveTrainerStudentSubjectDao(subject);
	}
	
	//
	@GetMapping(value="/getSubjectById/{subId}")
	public Subject getSubjectbyIdController(@PathVariable int subId) {
		return dao.getSubjectByIdDao(subId);
	}
	
}
