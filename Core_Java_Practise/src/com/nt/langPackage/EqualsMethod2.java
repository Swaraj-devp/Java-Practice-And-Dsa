package com.nt.langPackage;

public class EqualsMethod2 {

	int a =10;
	public static void main(String[] args) {
		
		EqualsMethod2  e2 = new EqualsMethod2();
		
		EqualsMethod2  e3 = new EqualsMethod2();
		
		System.out.println(e2.equals(e3));
	}
	@Override
	 public boolean equals(Object obj) {
	    EqualsMethod2 ex =(EqualsMethod2)obj;
	    if (this.a==ex.a) {
	    	return true;
			
		}
	    return false;
	}
	
	
	
}
