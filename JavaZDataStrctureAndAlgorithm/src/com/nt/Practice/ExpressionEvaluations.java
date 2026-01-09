package com.nt.Practice;

import java.util.Scanner;

public class ExpressionEvaluations {

	public static int evaluateExpression(String expression) {

		Stack stack = new Stack(expression.length());

		for (int i = 0; i < expression.length(); i++) {

			char ch = expression.charAt(i);

			// if it is digit
			if (Character.isDigit(ch)) {

				// ch =0
				stack.push(ch - '0');
			}

			else {

				int operand1 = stack.pop();

				int operand2 = stack.pop();

				switch (ch) {
				case '+': {

					stack.push(operand2 + operand1);
					break;
				}

				case '-': {

					stack.push(operand2 - operand1);
					break;
				}

				case '/': {

					stack.push(operand2 / operand1);
					break;
				}

				case '*': {

					stack.push(operand2 * operand1);

					break;

				}
				default:
					throw new IllegalArgumentException("Unexpected value: " + ch);
				}
			}
		}

		int result = stack.pop();
		return result;

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter postFix Expression[12+] here");

		String ex = sc.next();

		int result = evaluateExpression(ex);

		System.out.println("output :" + result);
	}

}
