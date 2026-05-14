package com.ibm.spring_core_technology.annotation.autowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ibm.spring_core_technology.annotation.configuration.MyConfig;

public class Driver {

	public static void main(String[] args) {
		
		ApplicationContext ap=new AnnotationConfigApplicationContext(MyConfig.class);
	
		B b=(B) ap.getBean("b");
		b.m2();
	}

}
