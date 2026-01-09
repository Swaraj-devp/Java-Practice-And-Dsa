package com.nt.method09;

public class Demo {

	/*
	 * 9.Create an add method with two parameters, perform its addition and return
	 * the addition. Catch that returned value in the main method and display in
	 * main the method.
	 */
	
    public int add(int a ,int b) {
    	
    	return a+b;

    	
	}
    
    public static void main(String[] args) {
		
    	Demo  d  =new Demo();
    	 int num1 = 5;
         int num2 = 7;
         
          int sum = d.add(num1, num2);
         
         
         System.out.println("The addition is " + sum);
     }
}


