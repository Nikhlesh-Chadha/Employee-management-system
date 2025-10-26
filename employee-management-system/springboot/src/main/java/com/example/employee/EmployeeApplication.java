package com.example.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeApplication {

	public static void main(String[] args) {

		SpringApplication.run(EmployeeApplication.class, args);
		System.out.println("Number of arguments: "+ args.length);
		for(int i=0; i<args.length; i++){
			System.out.println("Argument " + i+ ": "+ args[i]);
		}
	}


}
