package com.Task47;

public class Child1 extends Child {
	
	String Bike1="unicorn";
	int  Bike1price=150000;

	public static void main(String[] args) {

		Child1 c1=new Child1();
		System.out.println("multilevel inheritance");
		System.out.println("_____this is from child class____________");
		
		System.out.println(c1.bike);
		System.out.println(c1.bikePrice);
		
		System.out.println("____this is from parent class______");
		System.out.println(c1.car1);
		System.out.println(c1.carprice1);
	}

}
