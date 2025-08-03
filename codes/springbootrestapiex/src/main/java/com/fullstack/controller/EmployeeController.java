package com.fullstack.controller;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fullstack.model.Employee;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	List<Employee> employeeList=Stream.of(new Employee(121,"Snehal",45000.00),
			                              new Employee(122,"Shweta",40000.00),
			                              new Employee(123,"Nilesh",50000.00),
			                              new Employee(124,"Shital",45000.00),
	                                      new Employee(125,"Shreya",67000.00),
			                              new Employee(126,"Akshta",89000.00)).toList();


	//Sorted by id
	    @GetMapping("/sortbyid")
		public ResponseEntity<List<Employee>> sortbyId(){
			return ResponseEntity.ok(employeeList.stream().sorted(Comparator.comparing(Employee::getEmpId)).toList());
		}

		@GetMapping("/sortbyname")
	    public ResponseEntity<List<Employee>> sortbyname(){
			return  ResponseEntity.ok(employeeList.stream().sorted(Comparator.comparing(Employee::getEmpName)).toList());
		}

		@GetMapping("/sortbysalary")
	    public ResponseEntity<List<Employee>> sortbysalarydesc(){
			return ResponseEntity.ok(employeeList.stream().sorted(Comparator.comparing(Employee::getEmpSalary).reversed()).toList());
		}

		@GetMapping("/findbyname/{empName}")
	    public ResponseEntity<List<Employee>> findByName(@PathVariable String empName){
			return  ResponseEntity.ok(employeeList.stream().filter(emp->emp.getEmpName().equals(empName)).toList());
		}

}
