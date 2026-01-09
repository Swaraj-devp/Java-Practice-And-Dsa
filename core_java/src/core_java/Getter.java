package core_java;

public class Getter {
	
	private int id=101;
	private int salary=10000;
	private String name="swaraj";

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public static void main(String[] args) {
		
		Getter g=new Getter();
		
		System.out.println("ID:"+g.getId());
		System.out.println("NAME:"+g.getName());
		System.out.println("SALARY:"+g.getSalary());
		
	}

}
