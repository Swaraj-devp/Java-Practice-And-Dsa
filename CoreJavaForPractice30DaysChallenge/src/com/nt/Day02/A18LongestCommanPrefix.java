
package com.nt.Day02;

import java.util.Arrays;

public class A18LongestCommanPrefix {

	
	public static void main(String[] args) {
		
		String[] words = {"flower", "flow", "flight"};
        System.out.println("Longest Common Prefix: " + findLongestCommonPrefix(words));

        String[] words2 = {"dog", "dogy", "dogs"};
        System.out.println("Longest Common Prefix: " + findLongestCommonPrefix(words2));
  
	}

	private static String findLongestCommonPrefix(String[] strs) {
		 if (strs == null || strs.length == 0) {
	            return "";
	        }
		 
		 Arrays.sort(strs);
		 
		 // Compare first and last string (smallest and largest lexicographically)
		 String first = strs[0];
		 
		 String last =strs[strs.length-1];
		 
		 int i =0;
		 
		 while (i<first.length()&& i<last.length()&&first.charAt(i)==last.charAt(i)) {
			 
			 i++;
			
		}
		 
		 
		 
		return first.substring(0,i);// Return the common prefix
	}
}
