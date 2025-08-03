package com.intellismart.dao;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import com.intellismart.model.Employee;

@Component
public class EmployeeDaoImpl implements EmployeeDao{

	private static SessionFactory factory= new Configuration().configure().buildSessionFactory();
	@Override
	public void saveData(Employee employee) {
		
		Session session= factory.openSession();
		Transaction transaction= session.beginTransaction();
		session.save(employee);
		transaction.commit();
	}

	@Override
	public List<Employee> getAllData() {
		Session session= factory.openSession();
	
		return session.createQuery("from Employee").list() ;
	}

	@Override
	public void updateData(int empId, Employee employee) {
		// TODO Auto-generated method stub
		Session session= factory.openSession();
		Transaction transaction= session.beginTransaction();
		    
		
	}

	@Override
	public void deleteDataById(int empId) {
		// TODO Auto-generated method stub
		
	}

	
	
}
