package com.nt.langPackage;

public class StringBuilderDemo {

	
	    public static void main(String[] args) {
	      
	        StringBuilder sb = new StringBuilder("Hello");

	       
	        sb.append(" World");
	        System.out.println("After append: " + sb);

	        
	        sb.insert(5, ",");
	        System.out.println("After insert: " + sb);

	       
	        sb.reverse();
	        System.out.println("After reverse: " + sb);

	       
	        sb.delete(0, 5);
	        System.out.println("After delete: " + sb);

	      
	        sb.replace(0, 5, "Java");
	        System.out.println("After replace: " + sb);

	        
	        String finalString = sb.toString();
	        System.out.println("Final String: " + finalString);
	    }
	}

