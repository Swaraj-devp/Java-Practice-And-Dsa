package com.nt.array03;

import java.util.LinkedHashSet;

public class String16DuplicateString {

	//Remove Duplicate Strings from a String Array
	
	
	public static void main(String[] args) {
        String[] array = {"apple", "banana", "apple", "grape", "banana"};
        LinkedHashSet<String> set = new LinkedHashSet<>();

        for (String s : array) {
            set.add(s);
        }

        System.out.println("Array after removing duplicates:");
        for (String s : set) {
            System.out.print(s + " ");
        }
    }
}
