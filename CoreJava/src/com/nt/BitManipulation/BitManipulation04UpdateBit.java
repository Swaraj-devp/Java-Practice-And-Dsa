package com.nt.BitManipulation;

import java.util.Scanner;

public class BitManipulation04UpdateBit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int oper=sc.nextInt();
		
		//oper=1:set and oper=0:clear
		int n=5;//0101 ->0111->dec 7
		
		int pos=1;
		int bitMask=  1<<pos;
		
		if (oper==1) {
			//setOPeration
			
			
			int newNumber=bitMask|n;
			System.out.println(newNumber);
		}else {
			int newBitMask= ~(bitMask);
			
			int newNumber=newBitMask &n;
			System.out.println(newNumber);
		}
		
		
		
	}
}
