package ARRAY;

//WAP TO FIND LARGEST ELEMENT IN AN ARRAY

public class P7_largestNumArray {

	public static void main(String[] args) {
		
		int max=0;
		
		int a [] = {6,37,55,7,61};
		
		for(int i = 0; i< a.length; i++)
		{
			if (a[i] > max) 
			{
				max = a[i];
			}
			
			
		}
		System.out.println(max);


	}

}







