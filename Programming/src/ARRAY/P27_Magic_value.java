package ARRAY;

import java.util.Arrays;
import java.util.Scanner;

public class P27_Magic_value {

	public static void main(String[] args) {
		int sum=0;
		int sum1=0;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter size of an array");
		
		int n = sc.nextInt();
		int[] a = new int [n];
		int [] b = new int[n];
		
		
		
		System.out.println("Enter the element of an array");
		
		for (int i = 0; i < a.length; i++) 
		{
			a[i]  = sc.nextInt(); 
			b[i]=a[i];
		}
		System.out.println("Before sort " +Arrays.toString(a));
		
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
		System.out.println("After sort " +Arrays.toString(a));
		
		for (int i = 0; i < a.length; i++) 
		{
			if (a[i]==b[i]) 
			{
				System.out.println(a[i]);
				sum = sum + a[i];
			}
			else
			{
				
				
				sum1= sum1 + a[i];
			}
			
		}
		
		
		
		int magic = sum - sum1;
		
		
		System.out.println("magic value is " +magic);
		
		
		
		
		
	}

}
