package com.ibm.spring_core_technology.setter_injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BookingDriver {

	public static void main(String[] args) {
		
		ApplicationContext ap=new ClassPathXmlApplicationContext("dependency_injection.xml");
		
		Booking booking=  (Booking) ap.getBean("booking");
		
		System.out.println(booking);
	}
}
