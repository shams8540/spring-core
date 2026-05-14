package com.ibm.spring_core_technology.annotation.variable_injection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.ToString;
// if in base package there are two Customer class so identify uniqly we define in Component(Value="mycustomer")ok

@Getter
@ToString
@Component(value="mycustomer")  //make class name as id of bean in lowercase
public class Customer {

	@Value(value="1234")
	private int id;
	@Value(value="ashab")
	private String name;
	@Value(value="ashab@gmial.com")
	private String emial;
	
	
}
