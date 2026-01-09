package com.nt.NCR;

public class NCRProblem {

    // Iterative factorial function
    private static long fact(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // nCr function
    private static long nCr(int n, int r) {
        if (r > n) return 0; // Invalid case

        long factN = fact(n);
        long factR = fact(r);
        long factNR = fact(n - r);

        return factN / (factR * factNR);
    }

    public static void main(String[] args) {
        int n = 10;
        int r = 5;
        System.out.println("Result: " + nCr(n, r)); // Output: 252
    }
}
