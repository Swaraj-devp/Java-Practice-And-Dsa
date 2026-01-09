package exceptionhandling;

public class Finally {

	public static void main(String[] args) {
      int a=10;
      int b=0;
      
      System.out.println("before output");
      
      try {
    	  System.out.println(a/b);
    	  
      }catch(Exception e) {
    	  e.printStackTrace();
      }finally {
    	  System.out.println("Finally Block");
      }
      
      System.out.println("after output");
	}

}
/*
 * //finally block executes whether exception occured or not . every time
 * finally block will be execute whatever resources we are creating inside a try
 * block,we can close them on finally block
 */