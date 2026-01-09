package com.Task.java.langPackage;

public class DemoHashCode2 {

	//overriden hashcode method
	
	int a;
	
	DemoHashCode2(int a){
		this.a=a ;
		
	}
	
	public static void main(String[] args) {
		DemoHashCode2 d = new DemoHashCode2(101);
		
		DemoHashCode2 d1 = new DemoHashCode2(102);
		
		
		System.out.println(d.hashCode());
		System.out.println(d1.hashCode());
	}
	
	@Override
	public int hashCode() {
		
		return this.a;
	}
	
}
