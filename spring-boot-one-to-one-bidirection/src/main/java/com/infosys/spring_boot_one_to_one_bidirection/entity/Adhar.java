package com.infosys.spring_boot_one_to_one_bidirection.entity;

import java.io.Serializable;
import java.time.LocalDate;

import org.hibernate.query.sqm.CastType;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
import lombok.ToString;

@Data
@NoArgsConstructor

@Entity
public class Adhar implements Serializable{

	@Id
//	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "adhar_seq")
//	@SequenceGenerator(name="adhar_seq",sequenceName = "adhar-sequence",initialValue=3256786,allocationSize = 4)
	private int id;
	private String fatherName;
	private LocalDate dob;
	
	@OneToOne( mappedBy = "adhar")
	@JsonIgnore  //in postman 
	private Person person;
	
	@Override
	public String toString() {
		return "Adhar [id=" + id + ", fatherName=" + fatherName + ", dob=" + dob;
	}
	//
	
	

}
