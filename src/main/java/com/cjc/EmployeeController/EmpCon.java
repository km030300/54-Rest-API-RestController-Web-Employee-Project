package com.cjc.EmployeeController;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.model.Employee;

@RestController
public class EmpCon {
	
	@RequestMapping(value = "/emplist")
	public List<Employee> le(){
		
		Employee em=new Employee(101, "Don", 450000);
		Employee em2=new Employee(102, "Jhon", 78022.0);
		Employee em3=new Employee(103, "Sunnny", 980030.12);
		
		List<Employee> list = Arrays.asList(em,em2,em3);
		return list;
		
	}
	
	@RequestMapping(value = "/datafetch")
	public String empstring() {
		
		String msg="Employee Data Fetch";
		return msg;
	}
	
	@RequestMapping(value = "/empdata")
	public Employee empdata() {
		
		Employee em=new Employee(1111, "Baburo", 17);
		return em;
	}

}
