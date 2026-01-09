package com.nt.MultipleInheritance;

public class Car implements Tyre, Model {

	public String brand;
	public String tyreType;
	public String model;

	
	public Car(String brand, String tyreType, String model) {
		super();
		this.brand = brand;
		this.tyreType = tyreType;
		this.model = model;
	}

	public void displayTyreInfo() {
        System.out.println("Tyre Type: " + tyreType);
    }

    public void displayModelInfo() {
        System.out.println("Model: " + model);
    }

   public  void displayCarInfo() {
        System.out.println("Brand: " + brand);
    }

   
   public static void main(String[] args) {
       Car car = new Car("Ferrari", "Sport Tyres", "F8 Tributo");
       car.displayCarInfo();
       car.displayTyreInfo();
       car.displayModelInfo();
   }
}
