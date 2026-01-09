package com.Task03;

import com.Task.Employee;

public class Demo {

	public static void main(String[] args) {
     
		Employee e =new Employee();
		e.setId(101);
		e.setName("sam");
		e.setSal(1000);
		
		System.out.println(e.getId());
		System.out.println(e.getName());
		System.out.println(e.getSal());
	}
	

}
