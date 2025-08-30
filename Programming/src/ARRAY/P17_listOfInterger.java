package ARRAY;

//WAP TO FIND NUMBER OF INTEGERS WHICH ARE STRICTLY LESS THEN K

import java.util.Scanner;

public class P17_listOfInterger {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please Enter value of k");
		int k = sc.nextInt();
		
		System.out.println("Please enter size of an array");
		int n = sc.nextInt();
		int[] p = new int [n];
		System.out.println("Enter the element of an array");
		
		for (int i = 0; i < p.length; i++) {
			p[i]  = sc.nextInt(); 
		}
		
//		int k=10;
		int count=0;
		
		for (int i = 0;  i< p.length; i++) {
			if (p[i]<k) {
				count= count +1;
				
			}
		}
		System.out.println(" ");		
		System.out.println( "Total no of elements less then k are =" +count);

	}

}
