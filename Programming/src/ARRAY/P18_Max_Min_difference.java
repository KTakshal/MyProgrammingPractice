package ARRAY;

import java.util.Scanner;

public class P18_Max_Min_difference {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);

		
		System.out.println("Please enter size of an array");
		int n = sc.nextInt();
		int[] p = new int [n];
		System.out.println("Enter the element of an array");
		
		for (int i = 0; i < p.length; i++) {
			p[i]  = sc.nextInt(); 
		}
		
		int max= Integer.MIN_VALUE;
		int min= Integer.MAX_VALUE;
				
		for (int i = 0;  i< p.length; i++) //TO FIND Max number
		{ 
			if (p[i]>max) {
				max=p[i];
			}
		
		}
		
		
		for (int i = 0;  i< p.length; i++) //TO FIND Min number
		{ 
			if (p[i]<min) 
			{
			min=p[i];
			}

	
		}
	
		 
		int res = max - min;
		
		
		
		
		System.out.println(" ");		
		System.out.println( "Differnce between max and minimum value inside array is = " +res);

	}
}
