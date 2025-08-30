package PATTERN;

////WAP TO PRINT --1
//				 2 6
//				 3 7 10
//				 4 8 11 13 
//				 5 9 12 14 15
				 
				 


public class P13 {
	public static void main(String[] args) {
		int i=1;
		for (int r = 1; r <=5; r++) 
		{
			for (int c = 1; c <=5; c++) 
			{
				if ( c <= r  ) 
				{
					
					System.out.print( i + " " );
					i++;
	
				}
				else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
		}

	}
}
