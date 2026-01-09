package com.nt.Day04;

public class P01 {
    public static void main(String[] args) {
        String[] str = { "A", "b", "C", "D", "e", "F", "g", "H", "i", "J" };
        
        int index = 0; // To track the array index
        
        for (int i = 0; i < 4; i++) { // Loop for N rows
            for (int j = 0; j <= i; j++) { // Print (i+1) elements in each row
                System.out.print(str[index] + " ");
                index++;
            }
            System.out.println();
        }
    }
}
