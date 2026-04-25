package com.Guardrails_Project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class GuardrailsProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(GuardrailsProjectApplication.class, args);
	}

}
