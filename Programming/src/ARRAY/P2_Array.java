package ARRAY;

import java.util.Iterator;

//WAP to take input from user and print the values

import java.util.Scanner;

public class P2_Array {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter size of array");
		
		int n = sc.nextInt();
		

		int a [] = new int[n];
		System.out.println("Please enter the " +n + " elements");
		
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		for(int i=0;i<a.length;i++)
		{
			System.out.print( a[i] + "  ");
		}

		
	}

}
