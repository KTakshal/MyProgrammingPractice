package ARRAY;
//WAP TO FIND Smallest ELEMENT IN AN ARRAY

public class P8_SmallestNumArray {

	public static void main(String[] args) {
		int max=0;
		
		int a [] = {-6,37,-55,7,61};
		
		for(int i = 0; i< a.length; i++)
		{
			if (a[i] > max) 
			{
				max = a[i];
			}
		}
	
		
		int Max1=max;
		
		for(int i = 0; i< a.length; i++)
		{
			if (a[i] < Max1) 
			{
				Max1 = a[i];
			}
			
			
		}
		System.out.println("Smallest num in an array== "+Max1);


	}

}



////2nd way !!!!!


//int max=0;
//
//int a [] = {6,37,55,7,61};
//
//for(int i = 0; i< a.length; i++)
//{
//	if (a[i] > max) 
//	{
//		max = a[i];
//	}
//	
//	
//}
//System.out.println(max);

