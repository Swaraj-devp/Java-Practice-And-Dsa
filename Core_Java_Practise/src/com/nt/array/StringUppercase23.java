package com.nt.array;

public class StringUppercase23 {

	//Convert String to Uppercase without Using Built-in Functions
	
	
	public static void main(String[] args) {
		 String str = "hello world";
	        StringBuilder upperStr = new StringBuilder();

	        for (char c : str.toCharArray()) {
	            if (c >= 'a' && c <= 'z') {
	                upperStr.append((char) (c - 32));
	            } else {
	                upperStr.append(c);
	            }
	        }

	        System.out.println("Uppercase string: " + upperStr);
	    }
	
	}

