package com.nt.String;

import java.util.Scanner;

public class String01ReverseString {
    public static void main(String[] args) {
      
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter a String here");
        String str = sc.next();
        String str1 = "";
        char ch;

        for (int i = 0; i < str.length(); i++) {
              
              // extracts each character
            ch = str.charAt(i);

              // adds each character in
            // front of the existing string
            str1 = ch + str1; 
        }
      
        System.out.println(str1);
        
      
    }
    
    
}