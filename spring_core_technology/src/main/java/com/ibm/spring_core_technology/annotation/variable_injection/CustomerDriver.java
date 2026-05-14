package com.ibm.spring_core_technology.annotation.variable_injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ibm.spring_core_technology.annotation.configuration.MyConfig;
import com.ibm.spring_core_technology.annotation.constructor_injection.Employee;
import com.ibm.spring_core_technology.annotation.setter_injection.Student;

public class CustomerDriver {

	public static void main(String[] args) {
		
		ApplicationContext applicationContext=new AnnotationConfigApplicationContext(MyConfig.class);

		//variable injection
	Customer customer=	(Customer) applicationContext.getBean("mycustomer");
	
	System.out.println(customer);
	
	
	// setter injectin
	Student student=(Student) applicationContext.getBean("student");
	System.out.println(student);
	
	// constructor injection 
	
	Employee emp=(Employee) applicationContext.getBean("employee");
	System.out.println(emp);
	}

}
