package org.employee;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Entry {
	
	public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	List<Employee> employeeList=new ArrayList<>();
	boolean exit=false;
	
	while(!exit)
	{
		System.out.println("MENU:\n1. Add an Employee\n2. Display all Employees\n3. Display Employees for specific department\n4. Display count of employee of each department\n5. Sort Employee by joining date\n 6. Save data in a file\n 7. Load data from file 8.EXIT");
		System.out.println("Enter a choice:");
		switch(sc.nextInt())
		{
		case 1:
		{
			Employee objEmp = new Employee();
			System.out.println("Enter Employee ID: ");
			objEmp.setEmpID(sc.nextInt());
			
			System.out.println("Enter Employee Name: ");
			objEmp.setEmpName(sc.next());
			
			System.out.println("Enter Department(SALES, CLERK, MANAGER, ACCOUNTING, OPERATIONS): ");
			String deptName=sc.next().toUpperCase();
			objEmp.setDepartment(Department.valueOf(deptName));
			
			System.out.println("Enter joining date(yyyy-mm-dd): ");
			String dateInput=sc.next();
			try {
			LocalDate date=LocalDate.parse(dateInput);
			if(date.isAfter(LocalDate.now()))
				throw new EmployeeException("Invalid joining date");
			
			objEmp.setJoiningDate(date);
			employeeList.add(objEmp);
			System.out.println("Employee added successfully");
			}catch(EmployeeException e)
			{
				System.out.println(e.getMessage());
			}
			
		}break;
		
		case 2:
		{
			if(employeeList.isEmpty())
			{
			System.out.println("No employees available to display");
			break;
			}
			for(Employee e:employeeList)
				System.out.println(e);
			
		}break;
		
		case 3:
		{
			System.out.println("Enter department name: ");
			String deptName= sc.next().toUpperCase();
			
			Department selectedDept=Department.valueOf(deptName);
			System.out.println("Employees of department "+deptName);
			boolean found=false;
			
			for(Employee e:employeeList)
			{
				if(e.getDepartment()==selectedDept)
				{
					found=true;
					System.out.println(e);
				}
			}
			
			if(!found)
			{
				System.out.println("No Employee found in this Department");
			}
			
			
		}break;
		
		case 4:
		{
			if(employeeList.isEmpty())
				{
				System.out.println("No employees available to print");
				break;
				}
			Map<Department, Integer> deptMap=new HashMap<>();
			
			for(Employee e:employeeList)
			{
				Department dept=e.getDepartment();
				if(deptMap.containsKey(dept))
				{
					int currentCount=deptMap.get(dept);
					deptMap.put(dept, currentCount+1);
				}
				else
				{
					deptMap.put(dept, 1);
				}
			}
			
			System.out.println("Number of employees per department:");
			
			for(Department dept: deptMap.keySet())
			{
				System.out.println(dept+" : "+deptMap.get(dept));
			}
			
			
			
		}break;
		
		case 5:
		{
			if(employeeList.isEmpty())
			{
			System.out.println("No employees available to sort");
			break;
			}
			Collections.sort(employeeList);
			
			System.out.println("Employees sorted in order are:");
			for(Employee e:employeeList)
			{
				System.out.println(e);
			}
		}break;
		
		//SAVE
		case 6:
		{
			try(ObjectOutputStream stream=new ObjectOutputStream(new FileOutputStream("Employee.txt")))
			{
				try {
							stream.writeObject(employeeList);
							System.out.println("Data saved to file successfully");
							exit=true;
							
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
			} catch (FileNotFoundException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			} catch (IOException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
			
		}break;
		
		//LOAD
		case 7:
		{
			try(ObjectInputStream stream=new ObjectInputStream(new FileInputStream("Employee.txt")))
			{
				employeeList=(List<Employee>)stream.readObject();
				System.out.println("Data Loaded Successfully");
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
			
			
		}
		break;
		
		case 8:
			exit=true;
		break;
		
		}
		
	}
	}
}
