package com.nt.MostlyAsked;

import java.util.Scanner;

public class A01ReverseaString {

//	1. Reverse a String
//	Write a Java program to reverse a given string without using any built-in functions.

	
	public static void main(String[] args) {
		
		
		Scanner sc =  new Scanner(System.in); //creates the Scanner class object
		System.out.println("Enter A String For Reverse"); 
		
	  String Reverse =	sc.next();  
	  
	  char[] charArray =Reverse.toCharArray(); //convert the string into char array bcz string is immutable
	  
	  
	  int left =0,right=charArray.length-1;  //declreas the pointer
	  
	  while (left<right) {  
		
		  char temp =charArray[left]; //A temporary variable temp is used to hold the value of charArray[left].
		  charArray[left]=charArray[right];//The values at charArray[left] and charArray[right] are swapped.
		  charArray[right] =temp; 
		  left++;//left++ moves the pointer one step forward.
		  right--;//right-- moves the pointer one step backward.
		  
	}
	  
//	  for (int left = 0, right = charArray.length - 1; left < right; left++, right--) {
//		    char temp = charArray[left];
//		    charArray[left] = charArray[right];
//		    charArray[right] = temp;
//		}
	  
	  String reversedString =new String(charArray);//Converts the modified character array back into a string.
	  System.out.println("reversedString: " + reversedString);///Prints the reversed string to the console.
	  
	  sc.close();
	  
	  
	  
	}
}
