package com.nt.fundamentals;

import com.nt.Employee;

public class Demo03 {

	public static void main(String[] args) {
		
		Employee e = new Employee();
		e.setId(101);
		e.setName("swaraj");
		e.setSal(1000);
		
		System.out.println(e.getId()+" "+e.getName() +" "+e.getSal());
	}
}
