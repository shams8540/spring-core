package com.infosys.spring_boot_many_to_many_bidirection.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Doctor {

	@Id
//	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "doctor")
//	@SequenceGenerator(name = "doctor",sequenceName = "doctor_seq",initialValue =3322 ,allocationSize = 2)
	private int id;
	private String name;
	private String email;
	private String specialization;
	
	@ManyToMany(cascade = CascadeType.ALL)
	private List<Patient> patients;
}
