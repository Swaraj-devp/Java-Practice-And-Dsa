package com.nt.Day08;

public class S03SwapChar {

    public static void main(String[] args) {
        
        String str = "hello"; 
        
        int i = 0, j = 4; // Indices to swap
        
        char[] arr = str.toCharArray(); 
        
        // Swap characters at positions i and j
        char temp = arr[i]; 
        arr[i] = arr[j]; 
        arr[j] = temp;
        
        // Convert back to String
        String swapped = new String(arr); 
        
        // Print the swapped string
        System.out.println("Swapped String: " + swapped);
    }
}
