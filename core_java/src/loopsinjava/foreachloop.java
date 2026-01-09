package loopsinjava;

public class foreachloop {

	public static void main(String[] args) {
		
	  //foreachloop using array
		System.out.println("one-dimensioanl array");
		
		  int f[]= {10,20,30,40,50,60};
		  
		  for(int i: f) {
			  
			  System.out.println(i); 
		  
		  }
		  
		  System.out.println("Two-dimensional array");
		  
		  int x[][] ={{99,98},{1,2,3,4}};
		  
		  for(int i[]:x) {
			  
			  for(int b:i) {
				  System.out.println(b);
			  }
		  }
		  
		  System.out.println("three dimensional array");
		 
		
		int a[][][]= {{{10,20,30,40},{11,22,33,44}},{{13,14},{23,24}}};

		for (int b[][]:a) {
			
			for(int c[]:b) {
				
				for(int d:c) {
					System.out.println(d);
				}
			}
			
		}
	}

}
