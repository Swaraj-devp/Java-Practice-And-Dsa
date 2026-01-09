package com.Task41;

public class Demo {

	public static void main(String[] args) {

		String str ="Hello how are you shyam";
		
		char c ='o';
		int count=0;
		
		for (int i = 0; i < str.length(); i++) {
			
			if(str.charAt(i)==c){
				count++;
				
				if(count==3) {
					System.out.println("index of third occurence of 'o':"+i);
					break;
				}
				
			}
		}
	}

}
