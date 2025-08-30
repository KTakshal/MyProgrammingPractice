package Basicprogramm;
//WAP to find whether the number is armstrong number or not
//153 = 1*1*1 + 5*5*5 + 3*3*3=153 (3 digits so each digit multiply with n nmber of digits)

public class P35 {
	
	
	public static int countDigits(int n)
	{
		int count = 0;
		while( n!=0)
		{
			count ++;
			n =n/10;
		}
		return count;
		
	}
	
	public static int pow(int n,int p)
	{
		int res=1;
		for(int i=1;i<=p;i++)
		{
			res = res * n;
		}
		return res;
	}
	
	
	public static void main(String[] args) 
	{
		 int n=153;
		 int temp=n;
		 int sum=0;
		 int p= countDigits(n);
		
		 while (n!=0)
		 {
			 int d = n % 10;
			 sum = sum + pow(d,p);
			 n =n /10;
		 }
		 
		
		

			if (sum==temp)
			{
				System.out.println("it is an armstrong number");
			}
		 
		 else
		 {
			 System.out.println("it is  NOT an armstrong number");
		 }

	}


}
