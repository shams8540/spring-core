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
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Subject {
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "subject")
	@SequenceGenerator(name = "subject",sequenceName = "subject_seq",initialValue=30,allocationSize=2)
	private int id;
	private String name;
	private String authorName;
	
	@ManyToOne(cascade = CascadeType.ALL)
	private Student students;
	
	@ManyToOne(cascade = CascadeType.ALL)
	private Trainer trainer;
	
}
