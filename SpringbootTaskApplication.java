package com.example.springbootTask;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

// mvn clean install -DskipTests
// @SpringBootApplication
public class SpringbootTaskApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootTaskApplication.class, args);
	}

	@Bean
	CommandLineRunner run(webhookService service) {
		return args -> service.generateWebhook();
	}
}
