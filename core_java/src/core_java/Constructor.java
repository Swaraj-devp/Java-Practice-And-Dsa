package core_java;

public class Constructor {
	
	int id;
	String name;
	int salary;

	public Constructor(int id, String name, int sal) {
		
		super();
		this.id=id;
		this.name=name;
		this.salary=sal;
		
	}
	public static void main(String[] args) {
		
	
		
	
		
		Constructor c=new Constructor(101,"Swaraj",1000);
		System.out.println(c.id);
		System.out.println(c.name);
		System.out.println(c.salary);
		
	}

}
