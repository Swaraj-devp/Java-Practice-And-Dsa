package com.nt.langPackage;

public class EqualsMethod3 {

	// if we compare two variables using equals method then it compares data beacuse String class has overriden equals method
	
	public static void main(String[] args) {
		
		String  s = new String("sam");
		
		String s2 = new String("sam");
		
		System.out.println(s.equals(s2));
	}
}
