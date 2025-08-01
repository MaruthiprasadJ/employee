package com.micro_services.employee.swaggerConfig;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

	public OpenAPI customOpenApi() {
		return new OpenAPI().info(new Info().title("Employee Service API").version("v.1")
				.description("Swagger documentation for the Address Service"));
	}

}
