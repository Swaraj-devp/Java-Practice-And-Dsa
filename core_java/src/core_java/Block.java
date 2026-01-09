package core_java;

public class Block {
	
	int a=300;
	int b=150;

	public static void main(String[] args) {
		
		Block b=new Block();
		b.addition();
		System.out.println("-------------------------------------------------------------------------------");
		
		b.substraction();
		System.out.println("---------------------------------------------------------------------------------");
		
		b.multiplication();
		System.out.println("---------------------------------------------------------------------------------");
		
		b.division();
	}
	
	public void addition() {
		Block b=new Block();
		int add =b.a+b.b;
		System.out.println("addition is ="+add);
	}
	public void substraction() {
		Block b=new Block();
		int sub =b.a-b.b;
		System.out.println("substraction is="+sub);
	}
	
	public void multiplication() {
		
		Block b =new Block();
		int mul =b.a*b.b;
		System.out.println("multiplication is="+mul);
		
	}
public void division() {
		
		Block b =new Block();
		int div =b.a/b.b;
		System.out.println("division is="+div );
		
	}

}
