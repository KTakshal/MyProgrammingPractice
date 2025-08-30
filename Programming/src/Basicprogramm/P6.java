package Basicprogramm;
//WAP to find factorial of numbers from 1 to 10

public class P6 {


	public static void main(String[] args) {
		
		for (int n=1;n<=10;n++)
		{
			int fact =1;
			for (int i=1;i<=n;i++)
			{
				fact = fact*i;
				
			}
			System.out.println(fact);
			
		}
		
	}

}
