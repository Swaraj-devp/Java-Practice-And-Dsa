package com.nt.Practice;

public class ReverseStringUsingStack {

    // reverseString and return it
    public static String reverseString(String str) {

        Stack stack = new Stack(str.length());

        // loop to fetch characters one by one
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            stack.push(ch);
        }

        StringBuilder sb = new StringBuilder();

        while (!stack.isEmpty()) {
            char pop = (char) stack.pop();  // Fixed incorrect int type
            sb.append(pop);
        }

        return sb.toString();  // Returning the reversed string
    }

    public static void main(String[] args) {
        System.out.println(reverseString("hello"));
        System.out.println(reverseString("Swaraj"));
    }
}
