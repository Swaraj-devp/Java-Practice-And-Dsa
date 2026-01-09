package com.nt.Pattern01;

public class Pattern12HollowRombus {

    public static void main(String[] args) {
    	
//    	
//         *****
//        *   *
//       *   *
//      *   *
//     *****

        int n = 5; // Size of the rhombus

        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Print stars and hollow spaces
            for (int j = 1; j <= n; j++) {
                // Print star only on the border, else print space
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
