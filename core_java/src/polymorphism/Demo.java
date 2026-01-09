package polymorphism;

public class Demo {

	public static void main(String[] args) {
	
		Demo d =new Demo();
		d.addition(10,42,44.5f);
	}
	public void addition(int a) {
		System.out.println(a);
	}
	public void addition(int a,int b) {
		System.out.println(a+b);
	}
	
	public void addition(int a,int b,float c) {
		System.out.println(a+b+c);
	}
	public void addition(int a,int b,float c,int d) {
		System.out.println(a+b+c+d);
	}
	public void addition(int a,int b,float c,int d,float e) {
		System.out.println(a+b+c+d);
	}

}
