package ARRAY;

//SELECTION SORT

import java.util.Arrays;

public class P23_SelectionSort {

	public static void main(String[] args) {
		int [] a = {3,1,5,4,2};
		for (int i = 0; i < a.length; i++) 
		{
			int min=i;
			for (int j = i+1; j < a.length; j++)
			{
				if (a[j]<a[min]) 
				{
					min = j;

				}
			}
			
			int temp= a[i];
			a[i]=a[min];
			a[min]=temp;
			
			
		}
		System.out.println("After selection sorting \n" +Arrays.toString(a));

	}

}
