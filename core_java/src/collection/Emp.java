package collection;

public class Emp {
  
	private int id;
	private String name;
	private String company_name;
	private int salary;
	
	public Emp(int id, String name, String company_name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.company_name = company_name;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCompany_name() {
		return company_name;
	}

	public void setCompany_name(String company_name) {
		this.company_name = company_name;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	
    
		
	}


