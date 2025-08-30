package ARRAY;

import java.util.Arrays;
import java.util.Iterator;

public class P31_Reverse_Array {

	public static void main(String[] args) {
//		 int a [] = {4,8,6,7,1,4};
		 int a [] = {4,8,4,3,2,3,8,9,0,0,6,34,9};
		 int b[] = a.clone();
		 
		 System.out.println("Before reverse");
		 System.out.println(Arrays.toString(b));		
		 
		 int j=a.length-1;
	
		 for (int i = 0; i < a.length; i++) 
		 {
			a[i]=b[j]; // a[0]=b[5] 
			j--;
		
		}
		System.out.println("After reverse"); 
		System.out.println(Arrays.toString(a));
	}

}
