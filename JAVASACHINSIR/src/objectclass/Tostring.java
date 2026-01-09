package objectclass;


public class Tostring {
	
	int a=111;
	String s ="Swaraj Ghadage";
	

	public static void main(String[] args) {
      
		Tostring m=new Tostring(); 
		
		System.out.println(m.toString());
	}
	
	@Override 
	public String toString() {
		return "Roll No.:"+a+",Name:"+s;
	}

}


// to string() this method returns representation of object
//when we print any refernce variable , internaly JVM calls 
//to string() method