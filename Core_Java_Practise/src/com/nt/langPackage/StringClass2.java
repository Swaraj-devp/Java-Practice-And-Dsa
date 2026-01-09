package com.nt.langPackage;

public class StringClass2 {

	public static void main(String[] args) {
		
		
		String s1 ="sam";
		String s2="ram";
		String  s3 ="sam";
		
		System.out.println("Hashcode  of s21 :  "+ s1.hashCode());//113631
			 System.out.println("Hashcode  of s2 : " +s2.hashCode());//112670
			 System.out.println("Hashcode of s3 : "+s3.hashCode());//113631
			 System.out.println(s1 == s3);//true
			 System.out.println(s1.equals(s3));//true
			
	
			 }
	}
/*
 * Here, s1 and s3 will point to same object because if we use String literal
 * way to create String object, JVM creates object in String Constant Pool.
 * Whenever we create object in String constant pool, JVM will first check
 * whether the pool is already having the object with same data. If yes, it will
 * assign that same object to that variable, it will not create new object. But
 * object is not there in pool then it will create new object. Hence, while
 * creating string object for data sam second time, it will not create new
 * object. It will assign s3 to old object only.
 */
