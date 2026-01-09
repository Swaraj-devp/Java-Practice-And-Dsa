package com.nt.Multilevlnheritance;

public class Ferrari extends SportCar {

	public String tyreType;
	
	public Ferrari(String brand, String Model ,String tyreType) {
		super(brand, Model);
		
		this.tyreType =tyreType;
		
	}
	
	public void displayTyreInfo() {
        System.out.println("Tyre Type: " + tyreType);
    }
	
	public static void main(String[] args) {
        Ferrari ferrari = new Ferrari("Ferrari", "F8 Tributo", "Sport Tyres");
        ferrari.displayBrand();
        ferrari.displayModel();
        ferrari.displayTyreInfo();
    }

}
