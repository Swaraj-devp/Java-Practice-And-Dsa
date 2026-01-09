package com.nt.method10;

public class Demo {

	//10.Write a program which will explain to me the different ways to call non void methods.
	
	 public int add(int a, int b) {
	        return a + b;
	    }

	    // Method to subtract two numbers
	    public int subtract(int a, int b) {
	        return a - b;
	    }

	    // Method to multiply two numbers
	    public int multiply(int a, int b) {
	        return a * b;
	    }

	    // Method to divide two numbers
	    public double divide(int a, int b) {
	        if (b != 0) {
	            return (double) a / b;
	        } else {
	            System.out.println("Cannot divide by zero!");
	            return Double.NaN;
	        }
	    }

	    public static void main(String[] args) {
	        Demo demo = new Demo();

	        // Call add method
	        int sum = demo.add(5, 3);
	        System.out.println("Sum: " + sum);

	        // Call subtract method
	        int difference = demo.subtract(10, 4);
	        System.out.println("Difference: " + difference);

	        // Call multiply method
	        int product = demo.multiply(6, 7);
	        System.out.println("Product: " + product);

	        // Call divide method
	        double quotient = demo.divide(20, 4);
	        System.out.println("Quotient: " + quotient);
	    }
	
}
