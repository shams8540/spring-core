package com.infosys.spring_boot_one_to_many_bidirection.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Student {
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "student")
	@SequenceGenerator(name = "student",sequenceName = "student_seq",initialValue=70,allocationSize=2)
	private int id;
	private String name;
	private Long phone;
	
	@OneToMany(mappedBy = "student")
	private List<Subject> subjects;
	
	@ManyToOne(cascade = CascadeType.ALL)
	private Trainer trainer;
	
	
}
