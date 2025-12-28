package com.cjc.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cjc.app.constants.Credentials;
import com.cjc.app.model.Employee;
import com.cjc.app.service.EmployeeService;

@Controller
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;

	@RequestMapping(value = "/")
	public String handleFirstRequest() {
		return "index";
	}

	@RequestMapping(value = "/log")
	public String handleLogRequest() {
		return "login";
	}

	@RequestMapping(value = "/login")
	public String handleloginRequest(@RequestParam String username, @RequestParam String password, Model model) {
		System.out.println("Student USERNAME:" + username);
		System.out.println("Student PASSWORD:" + password);

		if (username.equals(Credentials.USERNAME) && password.equals(Credentials.PASSWORD)) {
			List<Employee> empList = employeeService.getAllEmployee();
			model.addAttribute("data", empList);
			return "success";
		}

		return "index";
	}

	@RequestMapping(value = "/reg")
	public String handleRegRequest() {
		return "register";
	}

	@RequestMapping(value = "/register")
	public String handleRegisterRequest(@ModelAttribute Employee employee) {
		System.out.println("In Controller Layer:" + employee);
		employeeService.saveEmployee(employee);
		return "index";
	}

	@RequestMapping(value = "/delete")
	public String handleDeleteRequest(@RequestParam int eid, Model model) {
		System.out.println("In Controller Layer:" + eid);
		List<Employee> empList = employeeService.deleteEmployee(eid);
		model.addAttribute("data", empList);

		return "success";
	}

	@RequestMapping(value = "/edit")
	public String handleEditRequest(@RequestParam int eid, Model model) {

		System.out.println("In Controller Layer:" + eid);

		Employee emp = employeeService.getEmployee(eid);

		model.addAttribute("data", emp);
		return "update";
	}

	@RequestMapping(value = "/update")
	public String handleUpdateRequest(@ModelAttribute Employee employee, Model model) {

		System.out.println("In Controller Layer:" + employee);
		employeeService.saveEmployee(employee);
		List<Employee> empList = employeeService.getAllEmployee();
		model.addAttribute("data", empList);
		return "success";

	}

}
