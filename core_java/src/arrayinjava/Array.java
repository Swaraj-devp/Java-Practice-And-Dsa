package arrayinjava;

public class Array {

	public static void main(String[] args) {
		//arrays in java
		System.out.println("****1-DIMENSIONAL ARRAY****");
		int a[]= {11,22,33,44,55,66,77};
		
		System.out.println(a[4]);//for print 55
		
		System.out.println("****TWO-DIMENSIONAL ARRAY****");
		
		//Two dimensional Array
		
		int arr[][]= {{32,33,45,67,89},{31,42,45,86,98}};
		System.out.println(arr[0][3]);//for print 1st curly brace array
				System.out.println(arr[1][2]);//for print 2nd curly brace array 
		
		System.out.println("****THREE DIMENSIONAL ARRAY****");
		
		int c[][][]= {{{1,2,3,4,5},{23},{12,13,14}},{{10,9,8,7}}};
		System.out.println(c[0][2][1]);//for print 13
		System.out.println(c[1][0][2]);//for print 8
		
	

}
}
		
