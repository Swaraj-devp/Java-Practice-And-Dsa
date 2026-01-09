package com.calculator;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {

		char mathoperator;

		float num1, num2, result;

		Scanner sc = new Scanner(System.in);

		System.out.println("choose an operator: +,-,*,/,% ");
		System.out.println("_____________________________________");
		mathoperator = sc.next().charAt(0);

		System.out.println("enter first number");
		num1 = sc.nextFloat();

		if (mathoperator == '+') {
			System.out.println("+");
		} else if (mathoperator == '-') {
			System.out.println("-");
		} else if (mathoperator == '*') {
			System.out.println("*");
		} else if (mathoperator == '/') {
			System.out.println("/");

			System.err.println("**- enter second number other than '0' -**");
		} else if (mathoperator == '%') {
			System.out.println("%");
			System.err.println("**- enter  second number other than '0' -**");

		} else {
			System.out.println("invalid operator");

		}

		System.out.println("enter second number");
		num2 = sc.nextFloat();

		switch (mathoperator) {

		case '+': {
			result = num1 + num2;
			System.out.println("addition:" + result);
			break;
		}
		case '-': {

			result = num1 - num2;
			System.out.println("substraction is:" + result);
			break;
		}
		case '*': {
			result = num1 * num2;
			System.out.println("multiplicaton is:" + result);
			break;
		}
		case '/': {
			result = num1 / num2;
			System.out.println("division is:" + result);
			break;
		}
		case '%': {

			result = num1 % num2;
			System.out.println("modulus is:" + result);
			break;
		}
		default: {
			System.out.println("please select correct arithmaticopertaor");
		}
		}

	}

}
