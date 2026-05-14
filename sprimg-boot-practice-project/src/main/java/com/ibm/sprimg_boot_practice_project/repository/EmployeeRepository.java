package com.ibm.sprimg_boot_practice_project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ibm.sprimg_boot_practice_project.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	
	@Query(value="SELECT e FROM employee_practice e ORDER BY id DESC")
	public List<Employee> sortEmployeeByIdDesc();
		
	
}
