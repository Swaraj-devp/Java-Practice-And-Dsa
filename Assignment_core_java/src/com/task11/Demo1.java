package com.task11;

import com.Task.Employee;
import com.Task09.Demo;

public class Demo1 {

	public static void main(String[] args) {
  
		
		  Employee emp =new Employee(101, "sam", 1000);
		 
		Demo.show(emp);//call show method using clas name
		show(emp);//call show method dircetly
		
		Demo d =null;
		
		d.show(emp);//call using refernce of object of same class 
		
		Demo d1 =new Demo();
		d1.show(emp);//call using refernce of object of same class
		
		emp.setSal(1000+100);
		show(emp);//call dircet show mathod
		d.show(emp);
		
	}

	public static void show(Employee emp) {

		System.out.println(emp.getId()+" "+ emp.getName()+" "+emp.getSal());
	
		
	}

}

