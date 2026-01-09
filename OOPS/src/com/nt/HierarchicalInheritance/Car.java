package com.nt.HierarchicalInheritance;

public class Car {

	public String brand;
   public  String tyreType;

   public  Car(String brand, String tyreType) {
        this.brand = brand;
        this.tyreType = tyreType;
    }

   public void displayCarInfo() {
        System.out.println("Brand: " + brand + ", Tyre Type: " + tyreType);
    }

}
