package com.infosys.spring_boot_many_to_many_bidirection.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

	@Id
//	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "patient")
//	@SequenceGenerator(name = "patient",sequenceName = "patient_seq",initialValue =7788 ,allocationSize = 2)
	private int id;
	private String name;
	private String email;
	private String disease;;
	
	@JsonIgnore  //during display time call each another repeatedly 
	@ManyToMany(mappedBy = "patients")
	private List<Doctor> doctors;
}
