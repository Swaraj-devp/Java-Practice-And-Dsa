package com.Task31;

import com.Task.Employee;

public class Demo {
	
	public static Object m1() {
	Employee emp =new Employee(101, "sam", 1000);
	return emp;
	}

	public static void main(String[] args) {
    
		Object returnedObject =m1();
		
		if (returnedObject instanceof Employee) {
			Employee returnedEmployee =(Employee)returnedObject;
			
			System.out.println("ID:"+returnedEmployee.getId()+" ,Name: "+returnedEmployee.getName()+ ", Salary: "+ returnedEmployee.getSal());
		}
		
		
	}

}
