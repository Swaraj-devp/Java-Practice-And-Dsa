package objectclass;

public class Hashcode {

	int a=10;
	String s="swaraj";
	
	public static void main(String[] args) {
		
		Hashcode h =new Hashcode();
		Hashcode h1=new Hashcode();
		
		
		String s="Priyanka";
		String s1="Priyanka";
		
		System.out.println(s.hashCode());
		System.out.println(s1.hashCode());

	}

}
//using this method we can get the hascode of an object
//hashcode is a unique value which we assign to object