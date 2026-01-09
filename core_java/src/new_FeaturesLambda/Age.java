package new_FeaturesLambda;

import java.util.function.Predicate;

public class Age {

	public static void main(String[] args) {

//		Predicate<Integer>p =(age) ->{
//			if(age>18)
//				return true;
//			else  
//				return false;
//	
//		};
//		
		Predicate<Integer>p1=age->age>18;//using predicate we can wriitten boolean value
		
		//System.out.println(p.test(20));
		System.out.println(p1.test(122));
	}
	
	

}
