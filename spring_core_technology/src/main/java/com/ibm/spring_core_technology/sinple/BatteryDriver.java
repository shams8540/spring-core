package com.ibm.spring_core_technology.sinple;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BatteryDriver {

	public static void main(String[] args) {
		BeanFactory beanFactory=new ClassPathXmlApplicationContext("customer.xml");
		
	           Hp hp=	(Hp) beanFactory.getBean("hp");
	            hp.serialNumber();hp.typeOfBattery();
	            
	          Lenovo lenovo=(Lenovo)beanFactory.getBean("lonovo");
	            lenovo.serialNumber();lenovo.typeOfBattery();

	}

}
