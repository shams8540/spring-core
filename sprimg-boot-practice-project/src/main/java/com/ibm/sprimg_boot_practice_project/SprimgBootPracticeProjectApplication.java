package com.ibm.sprimg_boot_practice_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.models.OpenAPI;

@SpringBootApplication
@OpenAPIDefinition(
		info =   @Info(
				title="student open api",
				description="student open api description",
				version="1.0.0"
				),
		servers=@Server(
				url="http://localhost:8181",
				description="student open api url"
								)
	
		
		)
public class SprimgBootPracticeProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(SprimgBootPracticeProjectApplication.class, args);
	}
	
//
//	@Bean
//	public OpenAPI openApi() {
//		return new OpenAPI()
//				.info(new Info()
//						.title("this is employee management system")
//						.description("project")
//						.version("1.0")
//						);
//	}
	
}
