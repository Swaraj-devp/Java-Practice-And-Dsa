package com.calculator;
import java.util.Scanner;

public class SumOfSquares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
        int N = scanner.nextInt();
        scanner.nextLine();

        
        String[] elements = scanner.nextLine().split(" ");
        int[] array = new int[N];
        for (int i = 0; i < N; i++) {
            array[i] = Integer.parseInt(elements[i]);
        }

       
        int sumOfSquares = array[0] * array[0] + array[1] * array[1];

       
        System.out.println(sumOfSquares);

        scanner.close();
    }
}