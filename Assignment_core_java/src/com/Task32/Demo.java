package com.Task32;

public class Demo {

	public static int m1(int i) {
		return i*i;
	}
	public static void main(String[] args) {

		int result =m1(5);//catching return value
		System.out.println(result);
		
		m1(7);//without catching return value
		
		int result2=100+m1(3);//call from  expression
		System.out.println(result2);
		
		
	}

}
