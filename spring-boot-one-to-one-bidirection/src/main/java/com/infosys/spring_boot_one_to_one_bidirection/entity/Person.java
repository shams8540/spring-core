package com.infosys.spring_boot_one_to_one_bidirection.entity;

import java.io.Serializable;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor

@Entity
public class Person implements Serializable{
  
	@Id 
//	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "person_seq")
//	@SequenceGenerator(name = "person_seq",sequenceName = "person_sequence",initialValue=10,allocationSize=2)
	private int id;
	private String name;
	private String email;
	
	@OneToOne(cascade = CascadeType.PERSIST)
	@JsonManagedReference
	private Adhar adhar;
	

	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", email=" + email + ", adhar=" + adhar + "]";
	}
	 //
	 
	
}
