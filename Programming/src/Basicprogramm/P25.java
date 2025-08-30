package Basicprogramm;

//WAP to check whether the number is niven number or not

public class P25 {

	public static void main(String[] args) {
		int n=27;
		int temp=27;
		int sum= 0;
		
		while(n !=0)
		{
			int d = n % 10;
			sum = sum + d;
			n = n / 10;
			
		}
		
		if (temp % sum ==0)
		{
			System.out.println("it IS a Niven number");
		}
		
		else
		{
			System.out.println("Not  a niven number");
		}
		
		

	}

}
