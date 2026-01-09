package com.nt.StringBuilder;

public class StringBuilder01 {

	public static void main(String[] args) {

		StringBuilder sb = new StringBuilder("Swara");

		System.out.println(sb);

		// char at index 0
		System.out.println(sb.charAt(0));

		// set char at index

		sb.setCharAt(0, 'P');

		System.out.println(sb);

		// insert

		sb.insert(0, 's');

		System.out.println(sb);

       //insert element
		sb.insert(2, 'w');

		System.out.println(sb);

		// delete element
		sb.delete(1, 3);

		System.out.println(sb);
		
		//append
		
		sb.append(" "+"ghadage");
		
		System.out.println(sb+"  length: " +sb.length());
		
		
		
		
		
		
	}
}
