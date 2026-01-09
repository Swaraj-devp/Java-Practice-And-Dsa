package objectclass;

public class Equals1 {
     int a=110;
     String s="swara";
	
	
	public static void main(String[] args) {
    
		Equals1 e =new Equals1();
		Equals1 e1= new Equals1();
		
		System.out.println(e.equals(e1));
		
	}
	
	@Override
	
	public boolean equals(Object obj) {
		
		Equals1 e1= new Equals1();
		
		if(e1.a== this.a) {
			return true;
		}
       return false;
		
	}

}
