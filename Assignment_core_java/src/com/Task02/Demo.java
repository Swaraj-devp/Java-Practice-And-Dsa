package com.Task02;

import com.Task.Employee;

public class Demo {

	public static void main(String[] args) {
      
		Employee e =new Employee(101, "sam", 1000);
		
		System.out.println(e.getId()+" "+ e.getName()+" "+ e.getSal());
	}

}
