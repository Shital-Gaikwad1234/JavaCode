package com.intellismart.dao;

import java.util.List;

import com.intellismart.model.Employee;

public interface EmployeeDao {

	public void saveData(Employee employee);
	public List<Employee> getAllData();
}
