package com.infosys.spring_boot_simple_crud_operation.response;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class ResponseEmployee<T> {  //to response postman or client for all status,messages

	private int statusCode;
	private String message;
	private T employeeData;
}
