package com.intellismart.model;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Getter
@Setter
public class Employee {

	@Id
	@GeneratedValue
	private int empId;
	private String empName;
	private String empAddress;
	private double empSalary;
	private long empContactNumber;
	
	@JsonFormat(pattern = "dd-MM-yyyy")
	private Date empDate;
}
