package com.infosys.spring_boot_simple_crud_operation.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.infosys.spring_boot_simple_crud_operation.dao.EmployeeDao;
import com.infosys.spring_boot_simple_crud_operation.entity.Employee;
import com.infosys.spring_boot_simple_crud_operation.exceptio.IdNotFoundException;
import com.infosys.spring_boot_simple_crud_operation.response.ResponseEmployee;
@Service
public class EmployeeService { //postman 

	@Autowired
	private EmployeeDao dao;
	@Autowired
	//private ResponseEmployee<Employee> responseEmployee;
	private ResponseEmployee<Object> responseEmployee;  //for below program
	//
//	public ResponseEmployee<Employee>  getEmployeeByIdDao(int empId){
//		Employee employee=dao.getEmployeeByIdDao(empId);
//		
//		if(employee!=null) {
//			responseEmployee.setStatusCode(HttpStatus.ACCEPTED.value());
//			responseEmployee.setMessage("data found");
//			responseEmployee.setEmployeeData(employee);
//			return responseEmployee;
//		}else {
//			responseEmployee.setStatusCode(HttpStatus.NO_CONTENT.value());
//			responseEmployee.setMessage("given id is not found");
//			responseEmployee.setEmployeeData(employee);
//			return responseEmployee;
//			
//			
//		}
//	}
	
	// upgrade for user define exception
	
	public ResponseEmployee<Object>  getEmployeeByIdDao(int empId){
		Employee employee=dao.getEmployeeByIdDao(empId);
		
		if(employee!=null) {
			responseEmployee.setStatusCode(HttpStatus.ACCEPTED.value());
			responseEmployee.setMessage("data found");
			responseEmployee.setEmployeeData(employee);
			return responseEmployee;
		}else {	
			
			try {
			throw new IdNotFoundException("given id is not found");
			}catch(IdNotFoundException e) {
				e.printStackTrace();
				responseEmployee.setStatusCode(HttpStatus.NOT_FOUND.value());
				responseEmployee.setMessage(e.getMessage());
				responseEmployee.setEmployeeData(null);
				return responseEmployee;
				
			}
		}
	}
}
