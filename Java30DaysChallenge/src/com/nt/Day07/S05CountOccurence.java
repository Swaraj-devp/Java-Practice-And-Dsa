package com.nt.Day07;

public class S05CountOccurence {

	public static void main(String[] args) {

		String str = "Attitude";
		
		str =str.toLowerCase();

		int A = 0;

		int T = 0;

		int I = 0;

		int U = 0;

		int E = 0;

		int D = 0;

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			switch (ch) {

			case 'a': {

				A++;
				break;
			}

			case 't': {

				T++;
				break;
			}

			case 'i': {

				I++;
				break;
			}

			case 'u': {

				U++;
				break;
			}

			case 'e': {

				E++;
				break;
			}

			case 'd': {

				D++;
				break;
			}

			default:
				throw new IllegalArgumentException("Unexpected value: " + ch);
			}
		}
		
		System.out.println("Count of A : " +A +" Count of T : "+T  + "  count of i : "+ I +" Count of u :" +U +" Count of e : "+E +"  Count of d: "+D);
	}
}
