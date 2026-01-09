package com.nt.Day02;

public class A12FindAllPermutations {

	
	public static void main(String[] args) {
		
		String str ="ABC";
		
		System.out.println("All permutations of the string: " + str);
		findPermutations(str, "");
	}

	//recursive method for find permutations of string
	private static void findPermutations(String str, String permutation) {
		
		
		if (str.isEmpty()) {
			System.out.println(permutation);
			return ;
		}
		
		//interative through each charcter of string
		for (int i = 0; i < str.length(); i++) {
			
			char ch =str.charAt(i);
			
			
			//create the removing string after the current charcter of string
			                 //start to last index       //int  currentindex+1
			String remaining =str.substring(0,i)+str.substring(i+1);
			
			// Recursively call the function with the remaining string and updated
						// permutation
			
			findPermutations(remaining, permutation+ch);
			
		}
		
	}
}
