package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Employee;
import com.demo.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/emp")
public class EmployeeController {
	
	private EmployeeService service;
	
	@Autowired
	public EmployeeController(EmployeeService service) {
		this.service = service;
	}
	
	@PostMapping("/add") 
	public ResponseEntity<Employee> addEmployee(@Valid@RequestBody Employee emp){
		Employee saved = service.addEmployee(emp);
		return new ResponseEntity<>(saved,HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(
	        @PathVariable("id") Long empid,
	        @Valid @RequestBody Employee emp) {

	    Employee updated = service.updateEmployee(empid, emp);
	    return new ResponseEntity<>(updated, HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEmployee(
			@PathVariable("id") Long empid){
		
		service.deleteEmployeeById(empid);
	    return  ResponseEntity.ok("EMployee deleted Successfully");
	}
	
	@GetMapping("/getAll")
	public List<Employee> getAllEmployees(){
		return service.getAllEmployees();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeByID(@PathVariable Long id){
		Employee emp = service.getEmployeeById(id);
		return ResponseEntity.ok(emp);
	}


}
