package ARRAY;

//WAP to find sum of  al data of an array 

public class P4_sumofarray {
	public static void main(String[] args) {
		int sum=0;
		
		int a [] = {10,20,30,40};
		
		//To print data of array
				for(int i = 0; i< a.length; i++)
				{
					
					sum = sum + a[i];
					
				}
				System.out.println("sum   ="+ sum);
				
				
		
	}
	
	

}
