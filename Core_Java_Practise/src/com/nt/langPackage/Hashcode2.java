package com.nt.langPackage;

public class Hashcode2 {
		int a;
		Hashcode2(int a){
		    this.a = a;
	}
		 public static void main(String[]args) {
				Hashcode2 d = new Hashcode2(101);
				Hashcode2 d2 = new Hashcode2(102);
				System.out.println(d.hashCode());
				System.out.println(d2.hashCode());
		}
		@Override
		public int hashCode() {
		return this.a;
		}
}