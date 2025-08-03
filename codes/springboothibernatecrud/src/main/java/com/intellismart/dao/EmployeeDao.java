package com.intellismart.dao;

import java.util.List;

import org.ietf.jgss.Oid;

import com.intellismart.model.Employee;

public interface EmployeeDao {

	public void saveData(Employee employee);
	public List<Employee> getAllData();
	public void updateData(int empId, Employee employee);
	public void deleteDataById(int empId);
	
}
