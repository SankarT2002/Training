package com.spring.EmployeeDetailsNtierArchitecture.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class DetailsController {

	@GetMapping
	public String addDetails() {
		return "employeedetails";
	}
}
