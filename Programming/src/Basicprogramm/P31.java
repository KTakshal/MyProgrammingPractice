package Basicprogramm;

//WAP to find strong number -- sum of factorials of digits == that number
//e.g 145 = 1 ! + 4 ! + 5 !

public class P31 {
	
	
	public static int factorial(int d) {
		int fact=1;
		for(int i=1;i<=d;i++)
		{
			fact = fact *i;
			//loop will execute d times 
			
		}
		return fact;
		

	}

	public static void main(String[] args) {
		int n=145;
		int temp =n;
		int sum=0;
		int fact=1;
		
		
		while(n !=0)
		{
			int d = n % 10;
			sum = sum + factorial(d);
		
			
			n = n / 10;
		}
		
		if(temp==sum) 
		{
			System.out.println("It is a Strong number");
		}
		else {
			System.out.println("Not a strong number");
		}
			

	}

}
