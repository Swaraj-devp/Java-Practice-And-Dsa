package com.Task50;

public class Demo implements Test{

	public static void main(String[] args) {

		Demo d =new Demo();
		d.Animal();
		d.Bike();
		
	}
	@Override
	public void Bike() {

		System.out.println("Bullet");
	}
	
	@Override
	public void Animal() {
       System.out.println("tiger");		
	}

}
