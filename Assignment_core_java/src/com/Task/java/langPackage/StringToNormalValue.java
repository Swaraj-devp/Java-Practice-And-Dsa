package com.Task.java.langPackage;

public class StringToNormalValue {

	public static void main(String[] args) {
		String s ="10";
		
		int i =Integer.parseInt(s);
		
		float f =Float.parseFloat(s);
		
		byte b =Byte.parseByte(s);
		
		short s1 =Short.parseShort(s);
		
		double d =Double.parseDouble(s);
		
		long l =Long.parseLong(s);
		
		boolean b1 = Boolean.parseBoolean(s);
		
		System.out.println(i+" " +f +" "+b +" "+s1 +" "+d +" "+l +" "+ b1 );
		
		
	}
}
