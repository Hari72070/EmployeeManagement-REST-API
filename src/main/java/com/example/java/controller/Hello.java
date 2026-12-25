package com.example.java.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.java.model.Employee;
import com.example.java.repo.EmployeeRepo;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class Hello {

	@Autowired
	EmployeeRepo employeeRepo;

	@GetMapping("/hello")
	String hello() {
		return "Hello bro!!";
	}

	@GetMapping("/empList")
	// for getting multiple employees data we use the below one
	List<Employee> getAllEmployeeDetails() {
		return employeeRepo.findAll();
	}

	@PostMapping("/postEmpList")
	Employee createEmployee(@RequestBody Employee employee) {

		return employeeRepo.save(employee);
	}

	@GetMapping("/getEmp/{eid}")
	Employee getEmployee(@PathVariable Integer eid) {
		return employeeRepo.findById(eid).orElseThrow();
	}
	@DeleteMapping("/delEmp/{eid}")
	String deleteEmployee(@PathVariable Integer eid) {
		employeeRepo.deleteById(eid);
		return "Employee deleted successfully with the eid of :" + eid;
		
	}
	@PutMapping("/updateEmp/{eid}")
	Employee updateEmployee(@RequestBody Employee employee, @PathVariable Integer eid)
	{
		Employee empFromDb = getEmployee(eid);
		empFromDb.setAge(employee.getAge());
		empFromDb.setCity(employee.getCity());
		empFromDb.setEname(employee.getEname());
		empFromDb.setSalary(employee.getSalary());
		empFromDb.setState(employee.getState());
		
		return employeeRepo.save(empFromDb);
	}
}
