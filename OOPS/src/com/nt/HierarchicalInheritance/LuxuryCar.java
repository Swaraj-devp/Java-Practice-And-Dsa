package com.nt.HierarchicalInheritance;

public class LuxuryCar extends Car {

	public String interiorMaterial;

	public LuxuryCar(String brand, String tyreType, String interiorMaterial) {
		super(brand, tyreType);
		this.interiorMaterial = interiorMaterial;

	}

	public void displayLuxuryCarInfo() {
		displayCarInfo();
		System.out.println("Interior Material: " + interiorMaterial);

	}

	public static void main(String[] args) {
		SportCar sportsCar = new SportCar("Ferrari", "Sport Tyres", "F8 Tributo");
		sportsCar.displaySportsCarInfo();

		LuxuryCar luxuryCar = new LuxuryCar("Mercedes", "Comfort Tyres", "Leather");
		luxuryCar.displayLuxuryCarInfo();
	}

}
