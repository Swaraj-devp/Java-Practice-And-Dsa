package com.nt.FunctionsMethods;

public class Demo02 {

	public int emp(int id ,String name) {
		
		System.out.println(id+" "+name);
		return id;
	}
	
	public static void main(String[] args) {
		
		Demo02 d2= new Demo02();
		d2.emp(101, "Swaraj");
	}
}
