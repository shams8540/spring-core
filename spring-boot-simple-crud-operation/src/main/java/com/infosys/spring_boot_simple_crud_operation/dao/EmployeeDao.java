package com.infosys.spring_boot_simple_crud_operation.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Repository;

import com.infosys.spring_boot_simple_crud_operation.entity.Employee;
import com.infosys.spring_boot_simple_crud_operation.repository.EmployeeRepository;

@Repository           //also used for config with  database
public class EmployeeDao {



	@Autowired
	private EmployeeRepository repository;
	
	//
	public Employee saveEmployeeDao(Employee employee) {
	return	repository.save(employee);
	
     }
	
	//save all
	public List<Employee> saveMultipleEmployeeDao(List<Employee> employees) {
		return	repository.saveAll(employees);
		
	     }
	
	
	//get by id
	public Employee getEmployeeByIdDao(int empId) {
		Optional<Employee> optional=repository.findById(empId);
		if(optional.isPresent()) {
			return optional.get();
		}else {
			return null;
		}
	}
	
	public List<Employee> getAllEmployeeDao(){
		return repository.findAll();
	}
	//update employee
	public Employee updateEmployeeDao(Employee employee,int id) {
		 Optional<Employee> optional=repository.findById(id);
		 if(optional.isPresent()) {
			 Employee emp=optional.get();
//			 emp.setId(employee.getId());
			 emp.setName(employee.getName());
			 emp.setEmail(employee.getEmail());
			 emp.setPhone(employee.getPhone());
			 return repository.save(emp);
		 }else {
			 System.out.println("id mismatch");
			 return null;
		 }
	}
	
	//delete
	public boolean deleteEmployeeByIdDao(int empId) {
		Employee employee=getEmployeeByIdDao(empId);
		if(employee!=null) {
			
			repository.deleteById(empId);
			return true;
		}else {
			return false;
		}
	}
	
	//sort employee by id in desc
//	public List<Employee> sortAllEmployeeByIdDescDao(){
//		return repository.sortsEmployeeByIdDESC();
//	}
//	
	
	//pagination 
	public Page<Employee> fetchEmployeeByPageNumberAndPageSizeDao(int pageNumber,int pageSize){
		return repository.findAll(PageRequest.of(pageNumber, pageSize));
	}
	
	//pagination and sorting
	public Page<Employee> fetchEmployeeByPageNumberAndPageSizeBySortingOrderDao(int pageNumber,int pageSize,String attribute){
		return repository.findAll(PageRequest.of(pageNumber, pageSize, Direction.DESC,attribute));
	}
	
}
