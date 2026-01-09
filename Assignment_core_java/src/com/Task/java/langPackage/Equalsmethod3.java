package com.Task.java.langPackage;

public class Equalsmethod3 {

	
	public static void main(String[] args) {
		
		String s = new String();
		
		
		String s1 = new String();
		
		
		System.out.println(s.equals(s1));
		
        String s3 = new String("sam");
		
		
		String s4 = new String("sam");
		
		
		System.out.println(s3.equals(s4));
		System.out.println("------------------------------------");
		System.out.println(s3==s4);
		
		
      String s5 = new String("sam");
		
		
		String s6 = new String("ram");
		
		
		System.out.println(s5.equals(s6));
	}
}
