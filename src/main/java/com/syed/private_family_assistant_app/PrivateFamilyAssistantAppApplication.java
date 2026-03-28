package com.syed.private_family_assistant_app;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Main Spring Boot application class for Smart Family Hub.
 * Configures OpenAPI documentation and enables async processing.
 */
@SpringBootApplication
@EnableAsync
@OpenAPIDefinition(
		info = @Info(
				title = "Smart Family Hub API",
				version = "1.0.0",
				description = "Production-ready API for family management, expenses, health tracking, and more",
				contact = @Contact(
						name = "API Support",
						email = "support@smartfamilyhub.com"
				),
				license = @License(
						name = "Apache 2.0",
						url = "https://www.apache.org/licenses/LICENSE-2.0.html"
				)
		)
)
@SecurityScheme(
		name = "bearer-jwt",
		type = SecuritySchemeType.HTTP,
		scheme = "bearer",
		bearerFormat = "JWT",
		description = "JWT authentication token",
		in = SecuritySchemeIn.HEADER
)
public class PrivateFamilyAssistantAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrivateFamilyAssistantAppApplication.class, args);
	}
}
