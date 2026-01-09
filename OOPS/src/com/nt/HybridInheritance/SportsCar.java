package com.nt.HybridInheritance;

public class SportsCar extends Car implements Tyre, Model {
	String model;
	String tyreType;

	SportsCar(String brand, String model, String tyreType) {
		super(brand);
		this.model = model;
		this.tyreType = tyreType;
	}

	@Override
	public void displayModelInfo() {
		System.out.println("Model: " + model);
	}

	@Override
	public void displayTyreInfo() {
		System.out.println("Tyre Type: " + tyreType);
	}


	public static void main(String[] args) {
		SportsCar sportsCar = new SportsCar("Ferrari", "F8 Tributo", "Sport Tyres");
		sportsCar.displayBrand();
		sportsCar.displayModelInfo();
		sportsCar.displayTyreInfo();
	}
}