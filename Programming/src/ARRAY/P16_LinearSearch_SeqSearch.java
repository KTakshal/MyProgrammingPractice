package ARRAY;

//WAP TO PERFORM LINEAR SEARCH

public class P16_LinearSearch_SeqSearch {


public static void main(String[] args) {
	int [] a = {7,2,5,1,8,6,4,5};
	int search=5;
	int count =0;
	int i = 0;
	for ( ; i < a.length; i++) 
	{
		if (a[i] == search) {
			count++;
			if (count!=0) {
				System.out.println("Element is present at " +i);
			}
			
			
		}

	}
	if (count!=0) {
		System.out.println("");
	}
	else {
		System.out.println("Element is not present ");
	}
	
}

}









//ANOTHER METHOD!!!!


//
//public static void main(String[] args) {
//	int [] a = {7,2,1,8,6,4,5};
//	int search=5;
//	boolean b=false;
//	int i = 0;
//	for ( ; i < a.length; i++) 
//	{
//		if (a[i] == search) {
//			b=true;
//			
//			break;
//			
//		}
//
//	}
//	if (b==true) {
//		System.out.println("Element is present at = " + i);
//	}
//	else {
//		System.out.println("Element is not present ");
//	}
//	
//}