package com.intellismart.dao;
import java.util.List;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.annotation.AnnotationConfigurationException;
import org.springframework.stereotype.Component;

import com.intellismart.model.Employee;

@Component
public class EmployeeDaoImpl implements EmployeeDao{
	
	//private static SessionFactory factory= new AnnotationConfigur
	
	@Override
	public void saveData(Employee employee) {
		// TODO Auto-generated method stub
	}
	@Override
	public List<Employee> getAllData() {
		// TODO Auto-generated method stub
		return null;
	}
}
