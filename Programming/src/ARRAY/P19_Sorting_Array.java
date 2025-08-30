package ARRAY;

import java.util.Arrays;
import java.util.Iterator;

public class P19_Sorting_Array {

	public static void main(String[] args) {
		
		int a [] = {4,1,3,2,5};
		System.out.println("Before Sorting");
		System.out.println(Arrays.toString(a));
		
		for (int i = 0; i < a.length; i++) 
		{
			for (int j = i+ 1; j < a.length; j++) 
			{
				if (a[i]> a[j]) 
				{
					int temp = a[i];
					a[i]= a[j];
					a[j]=temp;
				}
				
			}
		}
		System.out.println("After soorting");
		System.out.println(Arrays.toString(a));

	}

}
