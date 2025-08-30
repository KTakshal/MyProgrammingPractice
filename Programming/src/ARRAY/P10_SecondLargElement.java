package ARRAY;

//WAP TO FIND SECOND LARGEST ELEMENT IN AN ARRAY


public class P10_SecondLargElement {

	public static void main(String[] args) 
	
	{
		int large=Integer.MIN_VALUE;
		int slarge=Integer.MIN_VALUE;
		
		int a [] = {6,89,37,61, 55,7,61,89};
		
		for(int i = 0; i< a.length; i++)
		{
			if (a[i] > large) 
			{
				slarge=large;
				large= a[i];
				
			}
		
			else if(a[i] > slarge && a[i]!= large) 
			{
				slarge=a[i];

			}
		
		}
		
		System.out.println(slarge);
		

	}

}
