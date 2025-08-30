package ARRAY;

import java.util.Arrays;

public class P26_Insertion_char {

public static void main(String[] args) {
		
		char a [] = {'t','a','k','s','h','a','l'};
		
		System.out.println("Before Sort \n" +Arrays.toString(a));
		
		for (int i = 1; i < a.length; i++) 
		{
			char temp = a[i];
			int j=i;
			
			while (j>0 && a[j-1]<temp) 
			{
				a[j]=a[j-1];
				
				j--;
				
			}
			a[j]=temp;
			
		}
		
		System.out.println("After Sort \n" +Arrays.toString(a));

	}

}
