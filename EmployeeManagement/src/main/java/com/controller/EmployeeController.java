package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.model.Employee;
import com.service.EmployeeService;


@RestController
public class EmployeeController {

	
	@Autowired
	EmployeeService service;
	

	@PostMapping("/add")
	public Employee addEmployee(@RequestBody Employee e)
	{
		
	 return	service.addEmployee(e);
	}
	
	@GetMapping("/find/{id}")
	public Employee findEmployee(@PathVariable int id) {
		
		Employee emp=service.findEmployee(id);
		return emp;
		
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteEmployee(@PathVariable int id) {
		
		
		service.deleteEmployee(id);
	}
	
	
	@PutMapping("/update")
	
public Employee updateEmployee(@RequestBody Employee e) {
		
		return service.updateEmployee(e);
	}
}
