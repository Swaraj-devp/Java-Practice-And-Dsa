package collection;

public class Emp1 {

	public static void main(String[] args) {

		Emp e =new Emp(101, "swaraj ghadage", "tcs", 120000);
		Emp e1 =new Emp(102, "priyanka sawant", "tcs", 150000);
		Emp e2 =new Emp(103, "mayuri shinde", "infosys", 120000);
		Emp e3 =new Emp(104, "siddharth sawant", "mahindra", 110000);
		
		Emp2 e5=new Emp2();
		e5.Empdata(e,e1,e2,e3);
		
	}

}
