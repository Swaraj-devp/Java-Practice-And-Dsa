package com.Task.java.langPackage;

public class Demo {
//toString Methods
	
	int a =10;
	
	public static void main(String[] args) {
		Demo d =new Demo();
		System.out.println(d);
	}
	
	
	@Override
	public String toString() {
		
		return this.a+"";
	}
}
