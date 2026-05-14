package com.ibm.sprimg_boot_practice_project.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name="employee_practice")
public class Employee {

	@Id
	private int id;
	private String  name;
	private String email;
	private long phone;
}
