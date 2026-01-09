package core_java;

public class Abstract {
	
	int a=20;  //non static variable
	static int b=30; //static variable
	
	static float f=32.5f;

	public static void main(String[] args) {
		
		Abstract a=new Abstract();
		System.out.println(a.a);
		System.out.println("-----------------------------------------------------------------");
		
		System.out.println(b);
		
		int b=a.hello();
		System.out.println("return value="+b);
		
		

	}
	
	//ways to acces static variables
public int hello() {
	System.out.println("-----------------direct variable name---------------------");
	System.out.println(f);//direct variable name
	System.out.println("-----------with class name-------------------");
	System.out.println(Abstract.b);//with class name
	
	System.out.println("----------------with object ------------------------------------------");
	
	Abstract a=new Abstract();
	System.out.println(a.f);//with object
	System.out.println("-------------------------------------------------------------------------");
	
	
	
	return 20;
	
}
}
