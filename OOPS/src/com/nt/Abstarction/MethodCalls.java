package com.nt.Abstarction;

public class MethodCalls {

	
	public static void main(String[] args) {
		
		 Car myCar = new Car();
		 
	        Bike myBike = new Bike();
	        
	        // Calling the implemented methods
	        myCar.start(); // Car specific start method
	        myCar.stop();  // Common stop method

	        myBike.start(); // Bike specific start method
	        myBike.stop();  // Common stop method
		
	}
}
