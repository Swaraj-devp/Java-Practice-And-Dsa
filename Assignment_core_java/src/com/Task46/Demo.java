package com.Task46;

import com.Task.Employee;

public class Demo {

	public void encapsulatedData() {

		
		Employee e =new Employee(101, "sam", 101);
		
		System.out.println("employee id:"+e.getId());
		System.out.println("employee name:"+e.getName());
		System.out.println("employee salary:"+e.getSal());
		
		// here we can encapsulate empployee data
			
		}
	public static void main(String[] args) {
		Demo d =new Demo();
		d.encapsulatedData();
	}
	
}


