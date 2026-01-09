package arrayinjava;

public class Loops {

	public static void main(String[] args) {
		
		System.out.println("one-dimensional");
		int a[]= {12,13,14,15};
		
		for(int i=0;i<a.length;i++) {
			
			System.out.println(a[i]);
			
			System.out.println("--------------------------------------------");
			
		}
		System.out.println("Two-dimensional-arrays in loop");
		int arr[][]= {{10,20,90},{11,22,33,44,99}};
		
		for(int j=0;j<arr.length;j++) {
			
		for (int i = 0; i < arr[j].length; i++) {
			
			System.out.println(arr[j][i]);
			System.out.println("--------------------------------------------");
			
		}			
			
		}
		
		System.out.println("three-dimensional array");
		
		int b[][][]= {{{1,2,3},{21,22,27},{123,456,789}}};
		
		for (int i = 0; i < b.length; i++) {
			
			for (int j = 0; j < b[i].length; j++) {
				
				for (int j2 = 0; j2 < b[i][j].length; j2++) {
					
					System.out.println(b[i][j][j2]);
					
				}
				
			}
			
			
		}

	}

}
