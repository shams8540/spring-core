package com.ibm.spring_core_technology.annotation.configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScans;
import org.springframework.context.annotation.Configuration;


@Configuration       //ro make configuration class
@ComponentScan(basePackages = "com.ibm.spring_core_technology.annotation") //to provide base package
@ComponentScans({
	@ComponentScan(basePackages = ""),
	@ComponentScan(basePackages = "")
})
public class MyConfig  {

	
}
