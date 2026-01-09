package com.nt.langPackage;

public class String4 {

	public static void main(String[] args) {
		
		String s1 = "sam";
			System.out.println(s1.hashCode()+" "+s1);//113631
			
			
		s1 = "ram";
				System.err.println(s1.hashCode()+" "+s1);//112670
				
				
		String s2 = "sam";
			System.out.println(s2.hashCode()+" "+s2);//113631
			
			
		s2 = s2+" bye";
			System.err.println(s2.hashCode()+" "+s2);//1862450989
			
			
		
 }
}	
/*
 * This example tells us, we cannot modify string object. If we try to modify
 * String class object, it will create new object. That’s why string immutable.
 */