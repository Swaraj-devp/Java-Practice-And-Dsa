package exceptionhandling;

public class Classnotfound {

	public static void main(String[] args) throws ClassNotFoundException{
     
		Classnotfound c=new Classnotfound();
		c.view();
		try {
			System.out.println(10/0);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void view() throws ClassNotFoundException{
		Classnotfound c=new Classnotfound();
		c.show();
	}

	public void show() throws ClassNotFoundException{
		Classnotfound c=new Classnotfound();
		c.getClass().forName("Classnotfound");
	}

}

/*
 * //the java THROW keyword is used to declare an exception .it gives an
 * information to the programmer to there any error occur an exception.
 */