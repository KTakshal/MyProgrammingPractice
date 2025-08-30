package Basicprogramm;

//Wap to print the following series
//16 11 6 1 -4  1  6 11 16
//10 5 0 5 10

public class P30
{
	public static void demo(int n) 
	{
		if (n>0)
		{
			System.out.print(n + " ");
			demo(n-5);
		}
		System.out.print(n + " ");
	}
	
	
	public static void main(String[] args) {
		demo(16);

	}
	
}