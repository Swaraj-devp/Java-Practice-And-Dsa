package breakcontinue;

public class Continue {

	public static void main(String[] args) {
		
		for (int i = 0; i < 10; i++) {
			
			
			
			if(i==5) { //output 5 is missing 
				System.out.println("Remove 5 from list");
				continue;
			}
			
			System.out.println(i);
		}

	}

}
