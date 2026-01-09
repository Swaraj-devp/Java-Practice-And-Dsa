package core_java;

public class Parameters {

	public static void main(String[] args) {
		
		Parameters p=new Parameters();
		p.addition(20,22);//passed parameter
		p.hi();

	}
	
	//non parameterized method
	public void hi() {
		System.out.println("hello");
	}
	
	//parameterized method
public void addition(int a,int b) {
	System.out.println(a+b);
	
}
}
