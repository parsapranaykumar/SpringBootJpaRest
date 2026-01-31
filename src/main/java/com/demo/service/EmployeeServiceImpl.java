package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.EmployeeDao;
import com.demo.exceptions.ResourceNotFoundException;
import com.demo.model.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
	private EmployeeDao dao;
	
	public EmployeeServiceImpl(EmployeeDao dao) {
		this.dao = dao;
	}

	@Override
	public Employee addEmployee(Employee emp) {
		
		return dao.save(emp);
	}

	@Override
	public Employee updateEmployee(Long empid, Employee emp) {
		Employee existEmp=dao.findById(empid).orElseThrow(
			()-> new ResourceNotFoundException("Employee not Found" + empid)
		);
		existEmp.setEmpname(emp.getEmpname());
		existEmp.setEmpsal(emp.getEmpsal());
		existEmp.setEmpadd(emp.getEmpadd());
		return dao.save(existEmp);
	}

	@Override
	public Employee getEmployeeById(Long empid) {
		
		return dao.findById(empid).get();
	}

	@Override
	public void deleteEmployeeById(Long empid) {
		
		dao.deleteById(empid);
		
	}

	@Override
	public List<Employee> getAllEmployees() {
		
		return dao.findAll();
	}
	
	

}
