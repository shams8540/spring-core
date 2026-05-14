package com.infosys.spring_boot_one_to_many_bidirection.entity;


import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Trainer {
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "trainer")
	@SequenceGenerator(name = "trainer",sequenceName = "trainer_seq",initialValue=10,allocationSize=2)
	private int id;
	private String name;
	private String email;
	
	@OneToMany(mappedBy = "trainer")
	List<Student> students;
	
	@OneToMany(mappedBy="trainer")
	private List<Subject> subjects;
	
	

}
