package com.nt.Multilevlnheritance;

public class SportCar extends Car{

	String Model;
	public SportCar(String brand ,String Model) {
		super(brand);
		this.Model =Model;
		
	}
	
	public void displayModel() {
		
		
		System.out.println("Model" +Model);
	}
	
	

}
