package ARRAY;

import java.util.Arrays;

public class P1_ARRAY1 {
	
	public static void main(String[] args) {
		
		int a [] = {110,2,30,140,50} ;
		
		//add of an object
		System.out.println(a);
		
		
		
		//to find/count of element present in array
		System.out.println(a.length);
		
		
		//To print data of array
		for(int i = 0; i< a.length; i++)
		{
			System.out.println(a[i]);
		}
		
		//sort
				Arrays.sort(a);
				System.out.println("==================================");
				
				
				//To print data of array
				for(int i = 0; i< a.length; i++)
				{
					System.out.println(a[i]);
				}
				
	}

}
