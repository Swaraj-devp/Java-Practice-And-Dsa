package com.Task47;

public class Child extends Parent{

	String bike ="shine";
	int bikePrice=120000;
	
	public static void main(String[] args) {

		Child c =new Child();
		
		System.out.println("single inheritance");
		System.out.println("____________________________");
		
    System.out.println(c.car);
    System.out.println(c.carprice);
		
	}

}
