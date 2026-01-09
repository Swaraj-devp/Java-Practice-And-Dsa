package com.nt.task08;
//write a program for explaining use of char
public class Demo {

    public static void main(String[] args) {
        // declare a char varible
        char myChar = 'A';
        System.out.println("The character is: " + myChar);

        // unicode of charcter
        char unicodeChar = '\u0041'; // Unicode for 'A'
        System.out.println("The Unicode character is: " + unicodeChar);

        // Incrementing a char
        myChar++;
        System.out.println("Next character is: " + myChar);
		

        // Using char in a control statement or we can also use in switch case
        if(myChar == 'B') {
            System.out.println("It's a B!");
        } else {
            System.out.println("It is not B");
        }
    }
}
