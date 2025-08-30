package ARRAY;

import java.util.Arrays;
import java.util.Iterator;

public class P25_Insertion_sort {

	public static void main(String[] args) 
	{
		
		int a [] = {3,5,1,4,2};
		
		System.out.println("Before Sort \n" +Arrays.toString(a));
		
		for (int i = 1; i < a.length; i++) 
		{
			int temp = a[i];
			int j=i;
			
			while (j>0 && a[j-1]>temp) 
			{
				a[j]=a[j-1];
				
				j--;
				
			}
			a[j]=temp;
			
		}
		
		System.out.println("After Sort \n" +Arrays.toString(a));

	}

}
