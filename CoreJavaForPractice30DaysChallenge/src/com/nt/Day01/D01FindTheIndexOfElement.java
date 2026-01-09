package com.nt.Day01;

import java.util.Scanner;

public class D01FindTheIndexOfElement {

    public static void main(String[] args) {
        
        int[] arr = {45, 67, 89, 54, 62, 32, 14, 56, 78, 85};
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the Target Element ");
        int target = sc.nextInt();
        int index = -1; // Initialize index with -1 to indicate "not found"
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i; // Update index when the target is found
                break;    // Exit the loop as we found the target
            }
        }
        
        // Check if the target was found
        if (index != -1) {
            System.out.println("Element " + target + " is found at index: " + index);
        } else {
            System.out.println("Element " + target + " is not found in the array.");
        }
    }
}
