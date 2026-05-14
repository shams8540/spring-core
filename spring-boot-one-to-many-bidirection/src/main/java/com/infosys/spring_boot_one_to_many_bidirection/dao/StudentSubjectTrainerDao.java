package com.infosys.spring_boot_one_to_many_bidirection.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.infosys.spring_boot_one_to_many_bidirection.entity.Student;
import com.infosys.spring_boot_one_to_many_bidirection.entity.Subject;
import com.infosys.spring_boot_one_to_many_bidirection.repository.StudentRepository;
import com.infosys.spring_boot_one_to_many_bidirection.repository.SubjectRepository;
import com.infosys.spring_boot_one_to_many_bidirection.repository.TrainerRepository;

@Repository
public class StudentSubjectTrainerDao {

	@Autowired
	private TrainerRepository trainerRepository;
	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private SubjectRepository subjectRepository;
	
	//
	public Subject saveTrainerStudentSubjectDao(Subject subject) {
		Subject subject2= subjectRepository.save(subject);
		Student student=subject2.getStudents();
		student.setTrainer(subject2.getTrainer());
		studentRepository.save(student);
		return subject2;
		
		
	}
	
	//
	public Subject getSubjectByIdDao(int subId) {
		Optional<Subject> optional= subjectRepository.findById(subId);
		if(optional.isPresent()) {
		return	optional.get();
			
		}else {
			return null;
		}
	}
	
}
