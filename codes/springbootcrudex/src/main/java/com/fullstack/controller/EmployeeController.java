package com.fullstack.controller;

import com.fullstack.exception.RecordNotFoundException;
import com.fullstack.model.Employee;
import com.fullstack.service.EmployeeService;
import com.fullstack.service.IEmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
@Slf4j
public class EmployeeController {

    @Autowired
    private IEmployeeService employeeService;

    @PostMapping("/save")
    public ResponseEntity<Employee> save(@RequestBody Employee employee){
        return ResponseEntity.ok(employeeService.save(employee));
    }

    @GetMapping("/findbyid/{empid}")
    public ResponseEntity<Optional<Employee>> findById(@PathVariable int empid){

        return ResponseEntity.ok(employeeService.findById(empid));
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Employee>> findAll(){
        return ResponseEntity.ok(employeeService.findAll());
    }

    @PutMapping("update/{empId}")
    public  ResponseEntity<Employee> update(@PathVariable int empId,@RequestBody Employee employee){

        Employee employee1= employeeService.findById(empId).orElseThrow(()-> new RecordNotFoundException("record not found "));
        employee1.setEmpName(employee.getEmpName());
        employee1.setEmpSalary(employee.getEmpSalary());

        return ResponseEntity.ok(employeeService.update(employee1));
    }

    @DeleteMapping("/deletebyid/{empid}")
    public ResponseEntity<String> deleteById(@PathVariable int empid){
        employeeService.deleteById(empid);
        return ResponseEntity.ok("Data deleted successfully ");
    }
}
