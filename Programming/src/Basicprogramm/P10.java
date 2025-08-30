package Basicprogramm;
//WAP to check if  the number is prime number or not 
public class P10 {

	
	public static void main(String[] args) 
	{
		int n=11;
		int count=0;
		for(int i=1;i<=n;i++)
		{
			if (n % i == 0) 
			{
				count++;
			}
			
		}
			
		 if (count==2) {
			System.out.println("It is a prime number");
		}
		
		else
		{
			System.out.println("It is not a prime number");
		}
	
	}

}
