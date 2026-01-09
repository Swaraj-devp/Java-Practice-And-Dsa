package com.nt.Day04;

public class A05 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 6, 2, 4, 1, 3, 7, 2, 6, 9, 2};

        int[] countArr = new int[10]; // Array to store counts (0-9 index)

        // Step 1: Count occurrences of each number
        for (int i = 0; i < arr.length; i++) {
            countArr[arr[i]]++; 
        }

        // Step 2: Find the number with the highest count
        int maxCount = 0;
        int mostFrequentNumber = -1;

        for (int i = 0; i < countArr.length; i++) {
            if (countArr[i] > maxCount) {
                maxCount = countArr[i];
                mostFrequentNumber = i;
            }
        }

        // Step 3: Print counts of all numbers
        System.out.println("Number counts:");
        for (int i = 0; i < countArr.length; i++) {
            if (countArr[i] > 0) {
                System.out.println("Number " + i + " appears " + countArr[i] + " times.");
            }
        }

        // Step 4: Print the most frequent number
        System.out.println("Most frequent number: " + mostFrequentNumber + " (Count: " + maxCount + ")");
    }
}
