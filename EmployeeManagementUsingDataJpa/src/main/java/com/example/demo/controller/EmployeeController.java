package com.example.demo.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exceptions.EmployeeNotFound;
import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

import lombok.AllArgsConstructor;

//@Controller
@RestController
@RequestMapping("/employees")
@AllArgsConstructor
public class EmployeeController {// http:localhost:1235/employees

	
	EmployeeService service;
	

	@GetMapping("/message") // http://localhost:1235/employees/message
	// @ResponseBody
	public String getMessage() {
		return "Leave us we are getting sleep!!!";
	}

	@PostMapping("/save") // http://localhost:1235/employees/save
	public String createEmployee(@RequestBody @Validated Employee employee) {
		return service.saveEmployee(employee);
	}

	@PutMapping("/update") // http://localhost:1235/employees/update
	public String updateEmployee(@RequestBody Employee employee) {
		return service.updateEmployee(employee);
	}

	@DeleteMapping("/delete/{id}") // http://localhost:1235/employees/delete/{id}
	public String removeEmployee(@PathVariable int empId) {
		return service.deleteEmployee(empId);
	}

	@GetMapping("/fetch/{id}") // http://localhost:1235/employees/fetch/{id}
	public Employee getEmployee(@PathVariable("id") int empId) throws EmployeeNotFound {
		return service.getEmployee(empId);
	}

	@GetMapping("/fetchAll") // http://localhost:1235/employees/fetchAll
	public List<Employee> getAllEmployees() {
		return service.getEmployees();
	}

	@GetMapping("/fetchAllByDesg/{empDesg}") // http://localhost:1235/employees/fetchAllByDesg
	public List<Employee> getEmployeesByDesg(@PathVariable("empDesg") String empDesg) {
		return service.getEmployeesByDesg(empDesg);
	}

	@GetMapping("/fetchAllBetween") // http://localhost:1235/employees/fetchAllBetween
	public List<Employee> getAllEmployee(@RequestParam("sal1") int initialSal, @RequestParam("sal2") int finalSal) {
		return service.getEmployeesBetweenSal(initialSal, finalSal);
	}

	
}
