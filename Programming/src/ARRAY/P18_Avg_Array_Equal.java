package ARRAY;

//WAP TO FIND THE COUNT OF ELEMENTS OF AN INTEGER ARRAY WHICH ARE EQUAL TO THE AVG OF ALL ELEMENTS.

import java.util.Scanner;

public class P18_Avg_Array_Equal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		
		System.out.println("Please enter size of an array");
		int n = sc.nextInt();
		int[] p = new int [n];
		System.out.println("Enter the element of an array");
		
		for (int i = 0; i < p.length; i++) {
			p[i]  = sc.nextInt(); 
		}
		

		int count=0;
		int sum=0;
		
		for (int i = 0;  i< p.length; i++) //TO FIND SUM 
		
		{
			sum= sum + p[i];
			
		}
		 
		int avg = sum /p.length; //AVG FINDING
		
		for (int i = 0; i < p.length; i++) //TO COUNT THE NUMBER OF ELEMENTS
		{
			if (avg==p[i]) 
			{
				count++;
			}
			
		}
		
		
		System.out.println(" ");		
		System.out.println( "Number of  avg elements equal to elemdnts =" +count);

	}

}
