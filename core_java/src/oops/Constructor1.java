package oops;

public class Constructor1 extends Constructorchaining {

	public Constructor1(int id,String name) {
		super(id,name);
	}

	public static void main(String[] args) {
		
		Constructor1 c =new Constructor1(101,"sam");
	System.out.println(c.name);	
	System.out.println(c.id);

	}

}
