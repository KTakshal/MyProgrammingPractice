package ARRAY;

public class P20 {
	
	public static void PrimeNO() 
	{
		int [] a = {3,5,9,11,8,40,20,56,57};
		
		for (int i = 0; i < a.length; i++) 
		{
			int count =0;
			for (int j = 1; j <= a[i]; j++) 
			{
				
				if (a[i] % j == 0) {
					 count=count+1;
				}
				
			}
			if (count == 2)
			{
				System.out.println(a[i]);
			}
		}
		

	}
	
	//main method

	public static void main(String[] args) {
	
		PrimeNO() ;
		}

}
