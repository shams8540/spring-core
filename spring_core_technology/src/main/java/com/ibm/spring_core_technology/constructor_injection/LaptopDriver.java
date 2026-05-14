package com.ibm.spring_core_technology.constructor_injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LaptopDriver {

	public static void main(String[] args) {


		ApplicationContext ap=new ClassPathXmlApplicationContext("dependency_injection.xml");
		
		 Laptop laptop=(Laptop) ap.getBean("laptop");

		 System.out.println(laptop);
	}

}
