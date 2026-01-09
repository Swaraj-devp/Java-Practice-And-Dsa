package com.nt.Practice;

public class A21MinimumNoPalindrome {

    // Function to find the length of Longest Common Subsequence (LCS)
    public static int longestCommonSubsequence(String str1, String str2) {
        int n = str1.length();
        int[] dp = new int[n + 1];  // 1D DP array for storing results
        
        for (int i = 1; i <= n; i++) {
            int prev = 0;  // Store the previous value of dp[i-1]
            for (int j = 1; j <= n; j++) {
                int temp = dp[j];  // Temporarily store dp[j] value
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[j] = prev + 1;  // If characters match, extend LCS
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);  // Else take max of previous values
                }
                prev = temp;  // Update the prev value for the next iteration
            }
        }
        return dp[n];
    }

    // Function to calculate the minimum number of insertions required
    public static int minInsertions(String str) {
        String reversedStr = new StringBuilder(str).reverse().toString();  // Reverse the string
        int lpsLength = longestCommonSubsequence(str, reversedStr);  // LCS is LPS
        return str.length() - lpsLength;  // Min insertions = Length of string - LPS length
    }

    public static void main(String[] args) {
        String str = "abcda";
        int result = minInsertions(str);
        System.out.println("Minimum insertions required: " + result);
    }
}
