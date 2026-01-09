package polymorphism;

public class Demo2 {

	public static void main(String[] args) {

		   Demo2 d= new Demo2();
		   d.addition(10);
}
	public void addition(int a) {
		System.out.println(a);
		
	}
	//if parameters same datatype of variable should be different

	public void addition(int a,int b) {
		System.out.println(a+b);
	}
	public void addition(float a,int b) {
		System.out.println(a+b);
		
	}

}
