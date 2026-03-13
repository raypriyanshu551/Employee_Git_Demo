package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication//componentscan
public class EmployeeManagementApplication {

	public static void main(String[] args) {
		System.out.println("First line in sts after git");
		SpringApplication.run(EmployeeManagementApplication.class, args);
	}

}
