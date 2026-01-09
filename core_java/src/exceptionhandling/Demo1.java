package exceptionhandling;

public class Demo1 {

	public static void main(String[] args) {

		int a=20;
		int b=10;
		
		Demo1 d=new Demo1();
		
		System.out.println("Before output");
		
		try {
			d.getClass();
			Class.forName("Demo");
			System.out.println(a/b);
			
		}catch(ClassNotFoundException e){
			e.printStackTrace();
			
		}catch(ArithmeticException e) {
			e.printStackTrace();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		System.out.println("After output");
	}

}

// we can use multiple catch block with single try block
//but we can't use multiple try block with single catch block
//we can write multiple exceptions and Exception e is parent exception
//so this write always last of the all exceptions
