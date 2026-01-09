package com.nt.BitManipulation;

public class BitManipulation03ClearBit {

	
	public static void main(String[] args) {
		
		int n=5;
		
		int pos=2;
		
		int bitMask=1<<pos;
		
		
		int notBitMak=~(bitMask);
		
		int newNumber=notBitMak & n;
		
		System.out.println(newNumber);
		
	}
}
