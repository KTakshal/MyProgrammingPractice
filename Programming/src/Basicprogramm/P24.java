package Basicprogramm;
//WAP TO CHECK IT IS SPECIAL NUMBER OR NOT

public class P24 {

	public static void main(String[] args) {
		int n= 49;
		int temp=49;
		int sum=0;
		int prod=1;
		
		while(n != 0)
		{	
			int d= n % 10;
			sum = sum + d;
			prod = prod * d;
			
			n= n /10;
			
			
		}
		
		int result = sum + prod;
		if (result == temp )
		{
			System.out.println("It is a Special number");
		}
		
		else {
			System.out.println("It is not a special number");
		}
		
	}

}
