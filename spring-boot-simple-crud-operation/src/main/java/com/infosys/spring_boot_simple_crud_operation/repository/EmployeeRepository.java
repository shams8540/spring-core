package com.infosys.spring_boot_simple_crud_operation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.infosys.spring_boot_simple_crud_operation.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

//	@Query(value="SELECT e FROM employee e ORDER BY id DESC")
//	public List<Employee> sortsEmployeeByIdDESC();
//		
	
}
