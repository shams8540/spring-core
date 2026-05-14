package com.ibm.spring_core_technology.annotation.autowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class B {
      //1
	@Autowired
	A a;
	
	
	//2 setter injection using autowired
//	A a;
//	@Autowired
//	public void setA(A a) {
//		this.a=a;
//	}
	
	
	//3 constructor injection using autowired
//	A a;
//	@Autowired
//	public B(A a) {
//		this.a=a;
//	}
	
	  //this is method of b class
	public void m2() {
		a.m1();
		System.out.println("this m2 configuration ");
	}
}
