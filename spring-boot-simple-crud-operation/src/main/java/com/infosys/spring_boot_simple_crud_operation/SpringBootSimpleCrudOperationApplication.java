package com.infosys.spring_boot_simple_crud_operation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@SpringBootApplication
public class SpringBootSimpleCrudOperationApplication {

	public static void main(String[] args) {
		
		SpringApplication.run(SpringBootSimpleCrudOperationApplication.class, args);
	
		System.out.println();
		
	}
		
		//  to provide title description to swagger ui
		@Bean
		public OpenAPI openApi() {
			return new OpenAPI()
					.info(new Info()
							.title("employee-managenemt system")
							.description("this project")
							.version("1.0")
							);
		}

}



