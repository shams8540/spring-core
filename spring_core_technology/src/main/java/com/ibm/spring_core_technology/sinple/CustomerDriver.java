package com.ibm.spring_core_technology.sinple;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CustomerDriver {

	public static void main(String[] args) {
		BeanFactory beanfactory=new ClassPathXmlApplicationContext("customer.xml");
		Customer cus=(Customer) beanfactory.getBean("customer");
		cus.m1();
	}
}
