package com.nt.HierarchicalInheritance;

public class SportCar extends Car {

	public String model;

	public SportCar(String brand, String tyreType, String model) {
		super(brand, tyreType);
		this.model = model;

	}

	public void displaySportsCarInfo() {
		displayCarInfo();
		System.out.println("Model: " + model);
	}
}