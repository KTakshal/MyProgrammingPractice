package ARRAY;

public class P3_Array_evenno {

	public static void main(String[] args) {

		int a [] = {111,2,37,140,53} ;
		
		//To print data of array
		for(int i = 0; i< a.length; i++)
		{
			
			if(a[i] % 2==0)
			{
				System.out.println("Even number"+ "   " + a[i]);
			}
		}

	}

}
