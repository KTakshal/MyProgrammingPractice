package Basicprogramm;
//to check perfect number or not 
public class P12 {

	public static void main(String[] args) {
		int n=6;
		int sum=0;
		for(int i=1;i<n;i++) 
		{
			if (n % i == 0) 
			{
				System.out.println(i);
				sum =sum+i;
			}
			
		}
		if (n==sum) {
			System.out.println("it is a perfect number");
			
		}
		else {
			System.out.println("It is not a perfect number");
		}
		
		

	}
}
