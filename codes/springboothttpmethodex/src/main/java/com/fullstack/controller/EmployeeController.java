package com.fullstack.controller;

import com.fullstack.exception.RecordNotFoundException;
import com.fullstack.model.Employee;
import com.fullstack.service.IEmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
@Slf4j
public class EmployeeController {
    @Autowired
    private IEmployeeService employeeService;

    @PostMapping("/save")
    public ResponseEntity<Employee> save(@RequestBody Employee employee){
        log.info("@@@@@"+employee.getEmpName());
        return ResponseEntity.ok(employeeService.save(employee));
    }

    @GetMapping("/findbyid/{empid}")
    public ResponseEntity<Optional<Employee>> findById(@PathVariable int empId){
        return ResponseEntity.ok(employeeService.findById(empId));
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Employee>> findAll(){
        return ResponseEntity.ok(employeeService.findAll());
    }

    @PutMapping("/update/{empId}")
    public ResponseEntity<Employee> update(@PathVariable int empId,@RequestBody Employee employee){
        Employee employee1 = employeeService.findById(empId).orElseThrow(()->new RecordNotFoundException("Employee Id does not Exists"));
        employee1.setEmpName(employee.getEmpName());
        employee1.setEmpAddress(employee.getEmpAddress());
        employee1.setEmpSalary(employee.getEmpSalary());
        return ResponseEntity.ok(employeeService.update(employee1));
    }

    @PatchMapping("/changeaddress/{empId}/{empaddress}")
    public ResponseEntity<Employee> changeAddress(@PathVariable int empId,@PathVariable String empAddress){
        Employee employee1=employeeService.findById(empId).orElseThrow(()->new RecordNotFoundException("Employee Id does not Existes"));
        employee1.setEmpAddress(empAddress);
        return ResponseEntity.ok(employee1);
    }

    @DeleteMapping("/deletebyid/{empId}")
    public ResponseEntity<String> deleteById(@PathVariable int empId){
        Employee employee1=employeeService.findById(empId).orElseThrow(()->new RecordNotFoundException("Employee Id doesnot exists "));
        employeeService.deleteById(empId);
        return ResponseEntity.ok("Data Deleted successfully ");
    }
}
