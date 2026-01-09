package core_java;

public class Return {
	
	
	

	public static void main(String[] args) {
		
		Return r =new Return();
		
		String a=r.clg_name();
		System.out.println("clg_name="+a);
		System.out.println("-------------------------------------------------------------------");
		
		
		int id= r.number();
		System.out.println("id number="+id);
		System.out.println("------------------------------------------------------------------");
		
		String s=r.name();
		System.out.println("name="+s);
		System.out.println("--------------------------------------------------------------------");
		

		float pre=r.percentage();
		System.out.println("2nd yr percenatage="+pre);
		System.out.println("---------------------------------------------------------------");
		
		
		

	}
	
	public String clg_name() {
		return "GDMS";
	}
	
	public String name() {
		return "swara";
	}
	
public int number() {
	return 111;
}

public float percentage() {
	return 78.26f;
}
}
