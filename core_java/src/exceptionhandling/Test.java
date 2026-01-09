package exceptionhandling;

public class Test {

	public static void main(String[] args) {
      
		Test t=new Test();
		
		int a=20;
		
		int b=0;
		
		System.out.println("EXCEPTION HANDLING ");
		try {
			System.out.println(a+b);
			System.out.println(a/b);
		} catch(Exception e){
			e.printStackTrace();			
			System.out.println("divide by zero exception occurs");
			
		}
	}

}
