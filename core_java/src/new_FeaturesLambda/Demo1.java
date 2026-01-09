package new_FeaturesLambda;

public class Demo1 {

	public static void main(String[] args) {

		MathOperation m =(a, b) -> System.out.println(a+b);
		MathOperation m1 =(x, y) -> System.out.println(x-y);

		
		m.add(10, 10);
		m1.add(100, 50);
	}

}
