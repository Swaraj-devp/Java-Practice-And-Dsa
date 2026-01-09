package exceptionhandling;

public class Demo {
	
	int a=10;
	int b=0;

	public static void main(String[] args) {

		Demo d=new Demo();
		
		System.out.println("before output");
		
		
		System.out.println(d.a/d.b);
		
		System.out.println("after output");
	}

}
