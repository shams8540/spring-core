package com.ibm.spring_core_technology.constructor_injection;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Laptop  implements Serializable{

	private int id;
	private String name;
	private String color;
	private double price;
	
	
	
	//constructor injection by using xml file configuration 
	//only setter injection and constructor injection can be achieved by xml file container 
	
}
