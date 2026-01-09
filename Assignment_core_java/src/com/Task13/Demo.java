package com.Task13;

public class Demo {
	
	int x=10;
	
	public void show() {
		int x=100;
		System.out.println(x);// output should be 100
		
		System.out.println(this.x);//output shpould be 10
	}

	public static void main(String[] args) {
		
		Demo d =new Demo()
;
		d.show();
		
	}

}
//this.x  refers to the instance of the demo class
