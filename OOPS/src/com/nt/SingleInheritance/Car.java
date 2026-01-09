package com.nt.SingleInheritance;

public class Car {

	
	public String brand;
	
	public String color;

	public Car(String brand, String color) {
		this.brand = brand;
		this.color = color;
	}

	 public void displayInfo() {
	        System.out.println("Brand: " + brand + ", Color: " + color);
	    }
	
	
}
