package com.example.bfhl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.bfhl.controller")
public class BfhlApplication {

	public static void main(String[] args) {
		SpringApplication.run(BfhlApplication.class, args);
	}
	
}
