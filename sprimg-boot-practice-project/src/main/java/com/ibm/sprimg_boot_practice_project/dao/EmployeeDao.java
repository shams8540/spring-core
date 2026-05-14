package com.ibm.sprimg_boot_practice_project.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Repository;

import com.ibm.sprimg_boot_practice_project.entity.Employee;
import com.ibm.sprimg_boot_practice_project.repository.EmployeeRepository;

@Repository   // @Component=@Component + @repository + @service 
public class EmployeeDao {

	@Autowired
	private EmployeeRepository repository;
	
	
	//save employee
	public Employee saveEmployeeDao(Employee employee) {
		return repository.save(employee);
	}
	
	//save multiple employee
	public List<Employee> saveMultipleEmployeeDao(List<Employee> employee){
		return repository.saveAll(employee);
	}
	
	//get employee by id
	public Employee getEmployeeByIdDao(int empId) {
		Optional<Employee> optional= repository.findById(empId);
		if(optional.isPresent()) {
			return optional.get();
		}
		else {
			return null;
		}
	}
	
	//get all employees
	public List<Employee> getAllEmployeeDao(){
		return repository.findAll();
	}
	
	//delete employee by id
	public boolean deleteEmployeeByIdDao(int empId) {
	   Optional optional= repository.findById(empId);
	   if(optional.isPresent()) {
		  repository.deleteById(empId);
		  return true;
	   }
	   else {
		   return false;
	   }
	}
	
	//sorting using jpql query
	public List<Employee> sortAllEmployeeByIdDescDao(){
		return repository.sortEmployeeByIdDesc();
	}
	
	//paging
	public Page<Employee> fetchEmployeeByPagenumberAndPasizeDao(int pageNumber,int pageSize){
		return repository.findAll(PageRequest.of(pageNumber, pageSize));
	}
	
	//paging with sorting
	public Page<Employee> fetchEmployeebyPagenumberAndPagesizeBySortingOrderDao(int pageNumber,int pageSize,String attribute){
		return repository.findAll(PageRequest.of(pageNumber, pageSize,Direction.ASC,attribute));
	}
}
