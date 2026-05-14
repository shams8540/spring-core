package com.ibm.spring_core_technology.setter_injection;

import java.io.Serializable;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

//pojo classs implements serializable
//setter method injection
//@Setter
//@ToString
@Data
public class Booking implements Serializable{

	private int orderId;
	private String productName;
	private String customerName;
	private int productQuantity;
	
	
	
}
