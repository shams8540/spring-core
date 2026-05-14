package com.ibm.spring_core_technology.annotation.constructor_injection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.NoArgsConstructor;
import lombok.ToString;


@NoArgsConstructor
@ToString
@Component
public class Employee {

	private int id;
	private String name;
	
	public Employee(@Value(value = "1111")int id,@Value(value="bablu")String name) {
		this.id=id;
		this.name=name;
	}
}
