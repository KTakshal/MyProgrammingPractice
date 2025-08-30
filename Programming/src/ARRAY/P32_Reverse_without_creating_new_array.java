package ARRAY;

import java.util.Arrays;

public class P32_Reverse_without_creating_new_array {

	public static void main(String[] args) {
		int a [] = {4,1,2,3,5};
		 int j=a.length-1;
		for (int i = 0; i < a.length/2; i++) 
		{
			int temp=a[i];
			a[i]=a[j];
			a[j]=temp;
			j--;
			
		}
		System.out.println(Arrays.toString(a));
	}

}
