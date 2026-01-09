package new_FeaturesLambda;

import java.util.function.Function;

public class Test {

	public static void main(String[] args) {

		Function<Integer, Integer>f=i->i*i;//using lambda expression
		
		System.out.println("4*4::"+f.apply(4));
		System.out.println("66*66::"+f.apply(66));
		
	}

}
