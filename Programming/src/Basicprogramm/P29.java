package Basicprogramm;

//Wap to find sum of all the numbers in range  1-10 using method recurssion

public class P29 {
	static int sum=0;
	static int n=1;
	
	public static void sum(int n) 
	{
		if (n<=10) 
		{
			sum = sum + n;
			n=n+1;
			sum(n);
		}
	}
	

	public static void main(String[] args)
	{
		sum(1);
			System.out.println(sum);
		}
}

