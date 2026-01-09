package com.nt.task11;

public class Demo {

	//8.Write a program which will explain to me the local variable concept.
	
	
	public void display() {
		
		int a =10;//local variable a
		int b=20; //local variable b
		System.out.println(a+b);  //local varibale is used for if we want to use those varibale only within this method
	}
	public static void main(String[] args) {
		
		Demo d  =new Demo();
		d.display();
		
		//System.out.println(a+b); //here we want to access the local varibale a and b but here is error beacuse of 
		                         //local varibale is is only accessible in a block or method 
	}
}
