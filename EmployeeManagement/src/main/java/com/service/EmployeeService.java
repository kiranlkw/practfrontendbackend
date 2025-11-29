package com.service;

import com.model.Employee;

public interface EmployeeService {

	public Employee addEmployee(Employee e);
	public Employee findEmployee(int id);
	public void deleteEmployee(int id);
	public Employee updateEmployee(Employee e);
	
}
