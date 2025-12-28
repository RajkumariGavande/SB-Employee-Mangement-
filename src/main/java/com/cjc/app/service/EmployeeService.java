package com.cjc.app.service;

import java.util.List;

import com.cjc.app.model.Employee;

public interface EmployeeService {

	public void saveEmployee(Employee employee);
	
	public List<Employee> getAllEmployee();
	
	public List<Employee> deleteEmployee(int eid);
	
	public Employee getEmployee(int eid);
	
	
	
}
