package com.nt.langPackage;

public class Clone3 {

	A a;
	int y;
	
	public Clone3(A a,int y) {
		this.a=a;
		this.y=y;
	}
	
	public static void main(String[] args)throws CloneNotSupportedException {
		
		A a = new A();
		
		Clone3 c3 = new Clone3(a, 20);
		
		Clone3 c4  =(Clone3)c3.clone();
		
		c3.a.x=150;
		
		System.err.println(c3.a.x);
		System.out.println("12-----------------------------------------------------------");
		System.out.println(c4.y+" "+"this answer is c4.y");
		System.out.println("3-----------------------------------------------");
		System.err.println(c4.a.x+""+"this c4.a.x");
		System.out.println("4-----------------------------------------------------------");
		System.out.println(c3.hashCode());
		System.out.println("5--------------------------------------------------");
		System.err.println(c4.hashCode());
		
		}
	
	
	@Override
	protected Object clone()throws CloneNotSupportedException{
		
		A ax = new A();
		
		ax.x =this.a.x;
		Clone3 dx  = new Clone3(ax, this.y);
		
		return dx;
	}
	
}
