package com.nt.SingleInheritance;

public class SportCar extends Car {
	String Model;

	public SportCar(String brand, String color,String Model) {
		super(brand, color);

		this.Model =Model;
		
	}
	
	
	public void displaySoprtCarInfo() {
		
		displayInfo();
		System.out.println("Model" + Model);
		
		
	}
	public static void main(String[] args) {
		
		SportCar sportsCar = new SportCar("Ferrari", "Red", "F8 Tributo");
        sportsCar.displaySoprtCarInfo(); // Display brand, color, and model
	}

}
