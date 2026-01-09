package switchcase;

import java.util.Date;

public class Switch2 {

	public static void main(String[] args) {
		
		Date d=new Date();
		
		System.out.println(d);
		
		int day=d.getDay();
		
		switch(day){
		
		case 0:System.out.println("Today is Sunday");
		break;
		
		case 1:System.out.println("Today is Monday");
		break;
		
		case 2:System.out.println("Today is Tuesday");
		break;
		
		
		case 3:System.out.println("Today is Wedensday");
		break;
		
		
		case 4:System.out.println("Today is Thrusday");
		break;
		
		case 5:System.out.println("Today is Friday");
		break;
		
		case 6:System.out.println("Today is Saturday");
		break;
		}
		
		
	}

}
