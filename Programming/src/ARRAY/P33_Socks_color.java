package ARRAY;

//WAJP to match the color representing integer 

import java.util.Iterator;

public class P33_Socks_color {

	public static void main(String[] args) {
		int a [] = {1,2,1,2,1,3,2};
		
		int count=0;
		
		for (int i = 0; i < a.length; i++) 
		{
			for (int j = i+1; j < a.length; j++) 
			{
				
				if (a[i] == a[j] && a[i]!=0) {
					
					count++;
					a[j]=0;
					break;
				}
				
				
				
			}
			
			
		}
		System.out.println(count);
		

	}

}
