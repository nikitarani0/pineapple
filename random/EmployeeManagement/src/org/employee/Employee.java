package org.employee;

import java.io.Serializable;
import java.time.LocalDate;

public class Employee implements Comparable<Employee>, Serializable
{
	private static final long serialVersionUID =1L;
	private int empID;
	private String empName;
	private Department department;
	private LocalDate joiningDate;
	
	public Employee(int empID, String empName, Department department, LocalDate joiningDate) {
		super();
		this.empID = empID;
		this.empName = empName;
		this.department = department;
		this.joiningDate = joiningDate;
	}

	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public int getEmpID() {
		return empID;
	}

	public String getEmpName() {
		return empName;
	}

	public Department getDepartment() {
		return department;
	}

	public LocalDate getJoiningDate() {
		return joiningDate;
	}

	public void setEmpID(int empID) {
		this.empID = empID;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}

	@Override
	public String toString() {
		return "Employee [empID=" + empID + ", empName=" + empName + ", department=" + department + ", joiningDate="
				+ joiningDate + "]";
	}

	@Override
	public int compareTo(Employee o) {
		// TODO Auto-generated method stub
		return this.joiningDate.compareTo(o.joiningDate);
	}
	
	
	

}
