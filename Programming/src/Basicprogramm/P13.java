package Basicprogramm;
//WAP to find all the perfect number in the range 	1 to 1000
public class P13 {

	public static void main(String[] args) {
		
		
		for(int n=1;n<=1000;n++)// number range from 1 to 1000
		{
			int sum=0;
			for(int i=1;i<n;i++) //number range  which will divide n
			{
				if (n % i == 0) //if divisible then add it to the sum
				{
					
					sum =sum+i;
				}
				
			}
			if (sum==n) //condition to check whether number is perfect number or not
			{
				System.out.println(n);
				
			}
			
		}
		
		
		

	}

}
