package com.nt.fundamentals;

import com.nt.Employee;

public class Demo06 {

	 public void show(Employee e) {
		System.out.println(e.getId()+" "+e.getName() +" "+e.getSal());
		 
	}
	
	
	public static void main(String[] args) {
		
		Employee  e = new Employee(101, "swaraj", 10000);
		
		Demo06 d = new Demo06();
		
		d.show(e);
		
	}
}
