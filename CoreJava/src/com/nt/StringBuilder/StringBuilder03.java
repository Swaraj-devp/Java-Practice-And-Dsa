package com.nt.StringBuilder;

public class StringBuilder03 {

    public static void main(String[] args) {
        
        String name = "swaraj";
        
        // Create a StringBuilder with the original string
        StringBuilder sb = new StringBuilder(name);
        
        // Reverse the String
        sb.reverse();
        
        // Print the reversed string
        System.out.println("Reversed String: " + sb.toString());
    }
}
