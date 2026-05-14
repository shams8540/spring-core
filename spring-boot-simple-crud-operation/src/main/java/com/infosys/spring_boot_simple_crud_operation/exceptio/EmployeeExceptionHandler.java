package com.infosys.spring_boot_simple_crud_operation.exceptio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.infosys.spring_boot_simple_crud_operation.response.ResponseEmployee;

@ControllerAdvice   //to create exception handle
public class EmployeeExceptionHandler {

	@Autowired
	private ResponseEmployee<String> responseEmployee;
	
	@ExceptionHandler(exception =IdNotFoundException.class)  //which is handle exception
	public ResponseEntity<ResponseEmployee<String>> idNotFoundException (IdNotFoundException idNotFoundException){
		
		responseEmployee.setStatusCode(HttpStatus.NOT_FOUND.value());
		responseEmployee.setMessage(idNotFoundException.getMessage());
		responseEmployee.setEmployeeData(null);
		
		return new ResponseEntity<ResponseEmployee<String>>
		(responseEmployee,HttpStatusCode.valueOf(404));
	}
}
