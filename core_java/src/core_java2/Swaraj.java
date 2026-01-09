package core_java2;

public class Swaraj {
	
	static int a=90;

	public static void main(String[] args) {
		
		Swaraj s= new Swaraj();
		
		System.out.println(s.a);
		System.out.println(Swara.b);//same class same packages
		
		Swara sw=new Swara();// different class same packages
		sw.welcome();//different class same packages
		
		
	  sw.swaraj();
	  
	  sw.parshya();
		

	}
	

}
