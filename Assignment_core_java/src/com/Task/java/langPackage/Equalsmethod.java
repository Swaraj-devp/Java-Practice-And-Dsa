package com.Task.java.langPackage;

public class Equalsmethod {

	
	int a =10;
	
	public static void main(String[] args) {
		
		Equalsmethod e =new Equalsmethod();
		
		Equalsmethod e2 = new Equalsmethod();
		
		System.out.println(e.equals(e2));
	}
	
	
	@Override
	public boolean equals(Object obj ) {
		
		Equalsmethod e3 =(Equalsmethod)obj;
		
		if (this.a==e3.a) {
			return true;
		}
		return false;
	}
}
