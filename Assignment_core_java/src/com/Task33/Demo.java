package com.Task33;

import com.Task.Employee;

public class Demo {
	
	
	
	public static void show(Employee emp) {
       process(emp);
		System.out.println(emp.getId()+" "+emp.getName()+" "+emp.getSal());
		
		
	}
	public static void process(Employee emp) {
		emp.setId(101);
		emp.setName("sam");
		emp.setSal(1000);
	}
 
	public static void main(String[] args) {
		
		  Employee emp =new Employee(0, null, 0) ;
		  show(emp);
		  
		 
	}

}
