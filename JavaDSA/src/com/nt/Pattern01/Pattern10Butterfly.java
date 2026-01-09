package com.nt.Pattern01;

public class Pattern10Butterfly {

    public static void main(String[] args) {        
//    	*        *
//    	**      **
//    	***    ***
//    	****  ****
//    	**********
//    	**********
//    	****  ****
//    	***    ***
//    	**      **
//    	*        *
        int n = 5;

        // First half - Upper half
        for (int i = 1; i <= n; i++) {

            // 1st part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Spaces in the middle
            int spaces = 2 * (n - i);
            for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }

            // 2nd part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Second half - Lower half
        for (int i = n; i >= 1; i--) {

            // 1st part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Spaces in the middle
            int spaces = 2 * (n - i);
            for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }

            // 2nd part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
