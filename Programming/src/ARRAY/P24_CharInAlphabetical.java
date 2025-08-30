package ARRAY;

import java.util.Arrays;

public class P24_CharInAlphabetical {

	public static void main(String[] args) {
		
		char [] a = {'t','a','k','s','h','a','l'};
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
			
			char temp= a[i];
			a[i]=a[min];
			a[min]=temp;
			
			
		}
		System.out.println("After selection sorting \n" +Arrays.toString(a));

	}

}
