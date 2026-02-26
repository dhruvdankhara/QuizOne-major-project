package com.app.quizone_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class QuizoneBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(QuizoneBackendApplication.class, args);
	}

}
