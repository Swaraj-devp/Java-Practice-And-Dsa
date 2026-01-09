package com.nt.fundamentals;

import com.nt.Employee;

public class Demo30 {

	
	public static Employee m1() {
		
		Employee emp = new Employee(120, "swaraj", 14000);
		
		return emp;
	}
	
	public static void main(String[] args) {
		
		Employee e =m1();
		
		System.out.println(e.getId()+" "+e.getName() +" "+e.getSal());
		
	}
}
