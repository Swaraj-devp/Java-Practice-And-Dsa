package core_java2;

public class Swara {
	
	static int b=20;

	public static void main(String[] args) {
		
		Swaraj sw=new Swaraj();
		System.out.println(sw.a);
		////public is accessible for same class different 
		   //package and different package and different class
		

	}
	
	public void welcome() {
		
		System.out.println("welcome to java");
	}
	
	protected void parshya() {
		///protected is accessible for same class and another class of same package
		
		
		System.out.println("parshya");
		
		
		
	}
	
      void  swaraj() { 
	//default is accessible for same class another class of same package but it is not
		// accessible for different package and different class
		System.out.println("Swaraj"); //public is default
	}

	
}
