package com.ibm.sprimg_boot_practice_project.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.sprimg_boot_practice_project.dao.EmployeeDao;
import com.ibm.sprimg_boot_practice_project.entity.Employee;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController //@controller,@ResponseBody
@Tag(name="EmployeeController",description = "to perform operation on student")
public class EmployeeController {

	@Autowired
	private EmployeeDao dao;
	
	@RequestMapping(value="/getTodayDate")
	public String getTodayDate() {
		return LocalDate.now()+" ";
	}
	
	@Operation(
			summary = "post operation on student",
			description = "it is used to save the student data"
			)
	//save employee
	@PostMapping(value="/saveEmployee")
	public Employee saveEmployeeController(@RequestBody Employee employee) {
		return dao.saveEmployeeDao(employee);
	}
	
	@Operation(
			summary = "post operation on student",
			description = "it is used to save the student data"
			)
	//save multiple employee
	@PostMapping(value="/saveMultipleEmployee")
	public List<Employee> saveMultipleEmployeeController(@RequestBody List<Employee> employee){
		return dao.saveMultipleEmployeeDao(employee);
	}
	
	
	@Operation(
			summary = "get operation on student",
			description = "it is used to fetch the student data"
			)
	//get employee by id
	@GetMapping(value="/getEmployeeById/{empId}")
	public Employee getEmployeeByIdController(@PathVariable(name="empId") int empId) {
		return dao.getEmployeeByIdDao(empId);
	}
	
	
	@Operation(
			summary = "get operation on student",
			description = "it is used to fetch the student data"
			)
	//get all employee
	@GetMapping(value="/getAllEmployee")
	public List<Employee> getAllEmployeeController(){
		return dao.getAllEmployeeDao();
	}
	
	
	@Operation(
			summary = "delete operation on student",
			description = "it is used to delete the student data"
			)
	//delete by id
	@DeleteMapping(value="/deleteEmployeeById/{empId}")
	public ResponseEntity<String> deleteEmployeeByIdController(@PathVariable(name="empId") int empId) {
	boolean b=	dao.deleteEmployeeByIdDao(empId);
		if(b) {
			return new ResponseEntity<String>("data deleted",HttpStatus.ACCEPTED);
		}
		else {
			return new ResponseEntity<String>(" id not found ",HttpStatus.NOT_FOUND);
		}
	}
	
	//sort employee by id desc
	@GetMapping(value="/sortEmployeeByIdDesc")
	public List<Employee> sortEmployeebyIdDescController(){
		return dao.sortAllEmployeeByIdDescDao();
	}
	
	//paging
	@GetMapping(value="/fetchEmployeeByPage/{pageNumber}/{pageSize}")
	public Page<Employee> fetchEmployeeByPagenumberAndPagesize(@PathVariable(name="pageNumber") int pageNumber,@PathVariable(name="pageSize") int pageSize){
		return dao.fetchEmployeeByPagenumberAndPasizeDao(pageNumber,pageSize);
	}
	
	//paging with sorting
	@GetMapping(value="/fetchEmployeeByPageSorting/{pageNumber}/{pageSize}/{attribute}")
	public Page<Employee> fetchEmployeeByPagenumberAndPagesizeBySortingOrderController(@PathVariable(name="pageNumber") int pageNumber,@PathVariable(name="pageSize") int pageSize,@PathVariable(name="attribute") String attribute){
		return dao.fetchEmployeebyPagenumberAndPagesizeBySortingOrderDao(pageNumber, pageSize, attribute);
	}
}
