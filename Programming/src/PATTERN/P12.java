package PATTERN;

public class P12 {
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
