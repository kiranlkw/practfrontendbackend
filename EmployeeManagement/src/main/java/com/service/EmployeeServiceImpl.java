package com.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.EmployeeRepository;
import com.model.Employee;


@Service
public class EmployeeServiceImpl implements EmployeeService{

	
	@Autowired
	 EmployeeRepository employeeRepository;
	
	
	@Override
	public Employee addEmployee(Employee e) {
		
		return employeeRepository.save(e);
	}


	@Override
	public Employee findEmployee(int id) {
		
		Employee emp=employeeRepository.findById(id).orElse(null);
		return emp;
	}


	@Override
	public void deleteEmployee(int id) {
		
		employeeRepository.deleteById(id);
		
	}


	@Override
	public Employee updateEmployee(Employee e) {
		
		if(employeeRepository.existsById(e.getId()))
		{
			e.setId(e.getId());
		}
		return employeeRepository.save(e);
	}

	
}
