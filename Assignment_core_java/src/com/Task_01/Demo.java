package com.Task_01;

import com.Task.Employee;

public class Demo {

	
	
	public static void main(String[] args) {
		Employee e =new Employee(101, "sam", 1000);
		 Demo d = new Demo();
		System.out.println("Employee Data:");
		System.out.println("emp id:"+e.getId()+" ,name  :"+e.getName()+", salary"+e.getSal());
		
		

		
	}

}
