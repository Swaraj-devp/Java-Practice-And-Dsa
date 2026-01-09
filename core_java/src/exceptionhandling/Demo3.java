package exceptionhandling;

import java.util.Scanner;

public class Demo3 {

	public static void main(String[] args) {

		Scanner sc =new Scanner(System.in);
		
		System.out.println("enter first number");
		int a=sc.nextInt();
		
		System.out.println("enter second number");
		int b=sc.nextInt();
		
		if(b==0) {
			
			try {
				CustomException ce=new CustomException("please dont enter second number is zero");
				throw ce;
				
			}catch(CustomException e) {
				System.out.println(e.getMessage());
			}
	}else {
		int c=a/b;
		System.out.println("division is"+c);
	 }
 }
} /*
	 * custom exception is used to dispalay user defined message we can create
	 * custom exception class as given above
	 */