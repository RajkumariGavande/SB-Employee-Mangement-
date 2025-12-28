package com.cjc.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.model.Employee;
import com.cjc.app.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public void saveEmployee(Employee employee) {
		System.out.println("In Service Layer:" + employee);

		employeeRepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> list = employeeRepository.findAll();
		return list;
	}

	@Override
	public List<Employee> deleteEmployee(int eid) {
		employeeRepository.deleteById(eid);
		return employeeRepository.findAll();
	}
	@Override
	public Employee getEmployee(int eid) {
		Employee employee = employeeRepository.findById(eid).get();
		return employee;
	}

}
