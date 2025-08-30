package ARRAY;

//3rd largest

public class P11_3rdMaxNum {

	public static void main(String[] args) 
	{
		int large=Integer.MIN_VALUE;
		int slarge=Integer.MIN_VALUE;
		int tlarge= Integer.MIN_VALUE;
		
		int a [] = {6,-48,-40,23,36,-48,-48};
		
		for(int i = 0; i< a.length; i++)	
		{
			if (a[i] > large) 
				
			{
				
				//40
				slarge=large;
				large= a[i]; //48
			}
			else if(a[i] > slarge && a[i]!= large) 
			{
				slarge=a[i];

			}

		}
		
		
		for(int i = 0; i< a.length; i++)	
		{
			if (a[i] > tlarge && a[i]<slarge) 
				
			{
				
				tlarge= a[i]; 
			}
			
			else if(a[i] > tlarge && a[i]!= slarge && a[i]!=large) 
			{
				tlarge=a[i];

			}

		}
		
		System.out.println("Third max number= "+tlarge);
		System.out.println("Second max number= "+slarge);
		System.out.println("largest number= "+large);

	}

}
