package com.db.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
		System.out.println("Application started successfully!");
		System.out.println("Welcome to the Demo Application!");
		System.out.println("This application is designed to demonstrate basic Spring Boot functionality.");
	}

}
