package com.ibm.spring_core_technology.annotation.setter_injection;

import java.io.Serializable;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@Component
public class Student implements Serializable {

	private int id;
	private String name;
	private String email;
	
	@Value(value="4343")
	public void setId(int id) {     //create manualy setter method or with annotation
		this.id = id;
	}
	@Value(value="akash")
	public void setName(String name) {
		this.name = name;
	}
	
	@Value(value="akash@gmail.com")
	public void setEmail(String email) {
		this.email = email;
	}
	
	
}
