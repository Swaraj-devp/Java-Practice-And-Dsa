package core_java;

public class Variables {
	
	
	float f=232.5f;//global variable ,/class level variable

	public static void main(String[] args) {
		
		Variables v=new Variables();
		int a=v.hello();
		System.out.println(a);
		
		System.out.println("---------------------------------------------------------------------");
		
		v.hi();
		
	}
	
	public int hello() {
		return 20;
		
	
	}
	
	public void hi() {
		
		int b=30;//local variable
		System.out.println(b);
	}

}
