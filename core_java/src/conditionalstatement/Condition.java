package conditionalstatement;

public class Condition {

	public static void main(String[] args) {
		
		Condition c=new Condition();
		System.out.println("--------CONDITIONAL-STATEMENTS-----------------");
		
		System.out.println("1)check  number is even or odd");
		System.out.println("-------------------------------");
	     c.odd_even();
		
		System.out.println("------------------------------------------------");
		
		
		System.out.println("2)eligible for voating or not");
		System.out.println("-------------------------------");
		c.voating();
	}
	
	public static void odd_even() {
   int a=13;
		
		if(a%2==0) {
			System.out.println(" yes this number is even");
		}
		else {
			System.out.println(" not even this number is odd");
		}
	}
	public static void voating() {
		
		int age=20;
		
		if(age>18) {
			System.out.println(" yes you are eligible for voating");
		}
		else if(age==18){
			System.out.println("voting card in progress");
		}
		else {
			System.out.println(" no you are not eligible for voating");
		}
		
	}

}
