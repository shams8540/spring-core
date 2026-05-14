package com.infosys.spring_boot_simple_crud_operation.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Description;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_simple_crud_operation.dao.EmployeeDao;
import com.infosys.spring_boot_simple_crud_operation.entity.Employee;
import com.infosys.spring_boot_simple_crud_operation.response.ResponseEmployee;
import com.infosys.spring_boot_simple_crud_operation.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@CrossOrigin(origins ="http://localhost:5173")
public class EmployeeController {

	@Autowired
	private EmployeeDao dao;
	
	@Autowired
	private EmployeeService employeeService;
	
	@RequestMapping(value="/getTodayDate",method=RequestMethod.GET)
	public String getTodaysDate() {
		return LocalDate.now()+" ";
	}
	
	@PostMapping(value ="/saveEmployee")
	public Employee saveEmployeeController( @RequestBody Employee employee) {
		Employee employee2=dao.saveEmployeeDao(employee);
		System.out.println(employee);
		return employee2;
		//return dao.saveEmployeeDao(employee);  //or
	}

	//update employee
	@PutMapping(value = "/updateEmployee/{id}")
	public void updateEmployeeController(@PathVariable int id,@RequestBody Employee employee) {
		dao.updateEmployeeDao(employee, id);
	}
	
	@PostMapping(value="/saveMultipleEmployee")
	public List<Employee> saveAllEmployeeController(@RequestBody List<Employee> employees){
		return dao.saveMultipleEmployeeDao(employees);
	}
	// it uses for swagger api testing manually all discription provide
	@Operation(
			summary = "this is get employee by id api",
			description = "you can pass id which is present inside database",
			responses = {
					@ApiResponse(
					
					responseCode="200",
					description="if you will get 200 status in response data sucessfully",
					content=@Content(
							mediaType = "application/json",
							schema=@Schema(implementation = Employee.class)
							)
					),
					
					
					@ApiResponse(
							
							responseCode="500",
							description="if you will get 500 status in response means there will some exception occuredd",
							content=@Content(
									mediaType = "application/json",
									schema=@Schema(implementation = Employee.class)
									)
							)
			}
			
			)
	
	// for swagger
	@GetMapping(value="/getEmployeeById/{empId}")
	public ResponseEmployee<Object> getEmployeeByIdController(@PathVariable (name="empId") int empId){
		return employeeService.getEmployeeByIdDao(empId);  
	}
	
	
//	
//	@GetMapping(value="/getEmployeeById/{empId}")
//	public Employee getEmployeeByIdController(@PathVariable (name="empId") int empId){
//		return dao.getEmployeeByIdDao(empId);
//	}
	
	
	@GetMapping(value="/getAllEmployee")
	public List<Employee> getAllEmployeeController(){
		return dao.getAllEmployeeDao();
	}
	
	//delete
	@DeleteMapping(value="/deleteEmployeeById/{empId}")
	public ResponseEntity<String> deleteEmployeeByIdController(@PathVariable (name="empId") int impId) {
		boolean b=dao.deleteEmployeeByIdDao(impId);
		if(b) {
			return new ResponseEntity<String>("data deleted", HttpStatus.ACCEPTED);
		}
		else {
			return new ResponseEntity<String>("given id is not found", HttpStatus.NOT_FOUND);
		}
	}
	
	//
//	@GetMapping(value="/sortEmployeeByIdDesc")
//	public List<Employee> sortAllEmployeeByIdDescController(){
//		return dao.sortAllEmployeeByIdDescDao();
//	}
	
	//
	//pagination 
	       @GetMapping(value="/fetchEmployeeByPage/{pageNumber}/{pageSize}")
		public Page<Employee> fetchEmployeeByPageNumberAndPageSizeController(@PathVariable(name="pageNumber") int pageNumber,@PathVariable(name="pageSize") int pageSize){
			return dao.fetchEmployeeByPageNumberAndPageSizeDao(pageNumber, pageSize);
		}
	       
	     //pagination and sorting
	       @GetMapping(value="/fetchEmployeeByPageSorting/{pageNumber}/{pageSize}/{attribute}")
	   	public Page<Employee> fetchEmployeeByPageNumberAndPageSizeBySortingOrderController(@PathVariable(name="pageNumber") int pageNumber,@PathVariable(name="pageSize") int pageSize,@PathVariable(name="attribute") String attribute){
	   		return dao.fetchEmployeeByPageNumberAndPageSizeBySortingOrderDao(pageNumber, pageSize,attribute);
	   	}
	
	       // 
	       
}
