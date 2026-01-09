package com.Task.java.langPackage;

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
		
		System.out.println(c3.a.x);
		
		System.out.println(c4.y);
		
		System.out.println(c4.a.x);
		
		System.out.println(c3.hashCode());

		System.out.println(c4.hashCode());
		
		}
	
	
	@Override
	protected Object clone()throws CloneNotSupportedException{
		
		A ax = new A();
		
		ax.x =this.a.x;
		Clone3 dx  = new Clone3(ax, this.y);
		
		return dx;
	}
	
}
