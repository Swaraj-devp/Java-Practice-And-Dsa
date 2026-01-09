package com.nt.task13;

public class Demo {
//10.Write a program which will explain to me three ways to use static variables.
	
	 static int  val=100;
	 
	 
	 
	 public void display() {
		
		 System.out.println(val); // we can access static vairble in every method
	}
	 
	 public static void main(String[] args) {
		 
		System.out.println(val); // we can use static varibale without creting object
		
		
	}
	
}
