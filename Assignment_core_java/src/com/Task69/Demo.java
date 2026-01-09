package com.Task69;

import java.util.ArrayList;

import com.Task.Employee;

public class Demo {

//		//create another arrayList which contains Employees whose salary is more than 5000
//		 //display new list

	public static void main(String[] args) {

		ArrayList<Employee>al=new ArrayList<Employee>();
		al.add(new Employee(101, "sam", 10000));
		al.add(new Employee(102, "sameer", 2000));
		al.add(new Employee(103, "shyam", 3000));
		al.add(new Employee(104, "ram", 4000));
		al.add(new Employee(105, "ramesh", 15000));
		al.add(new Employee(106, "sameera", 60000));
		
		ArrayList<Employee>highSalaryList =new ArrayList<Employee>();
	

	for(Employee emp :al) {
		if(emp.getSal()>5000) {
			highSalaryList.add(emp);
		}
	
	}
	System.out.println("Salary more than 5000:"+highSalaryList);

}
}