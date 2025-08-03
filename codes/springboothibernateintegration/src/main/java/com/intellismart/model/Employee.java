package com.intellismart.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity

public class Employee {

	@Id
	@GeneratedValue
	
	private int empId;
	private String emName;
	private String empAddress;
	private double empSalary;
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	
	public Employee(String emName, String empAddress, double empSalary) {
		super();
		this.emName = emName;
		this.empAddress = empAddress;
		this.empSalary = empSalary;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmName() {
		return emName;
	}

	public void setEmName(String emName) {
		this.emName = emName;
	}

	public String getEmpAddress() {
		return empAddress;
	}

	public void setEmpAddress(String empAddress) {
		this.empAddress = empAddress;
	}

	public double getEmpSalary() {
		return empSalary;
	}

	public void setEmpSalary(double empSalary) {
		this.empSalary = empSalary;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", emName=" + emName + ", empAddress=" + empAddress + ", empSalary="
				+ empSalary + "]";
	}
	
	
	
	
	
}
