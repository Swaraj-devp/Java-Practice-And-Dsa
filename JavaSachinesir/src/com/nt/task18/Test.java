package com.nt.task18;

import com.nt.task17.Employee;

public class Test {

	public static void main(String[] args) {
		
		Employee  e =new Employee(Demo.id ,Demo.name,Demo.sal);
		
		System.out.println(e.getId() +" "+e.getName() +" "+e.getSal());
		
		
		
	}
}
