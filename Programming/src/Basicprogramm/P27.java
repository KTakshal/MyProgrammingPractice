package Basicprogramm;

//Without using any loop

public class P27 {
	
	
	public static void test(int n)
	{
		
		
		if(n <=5)
		{
			
			System.out.println(n);
			n++;
			test(n);
			
			
		}
		
	}

	public static void main(String[] args) {
		
		test(1);

	}

}
