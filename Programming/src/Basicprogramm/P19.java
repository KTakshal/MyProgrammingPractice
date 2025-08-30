
package Basicprogramm;

//WAP to find product of sum of all the even digits and 
//sum of all the odd digits and if number dont have odd or even number sum of numbers considered as zero

public class P19 {
	
	public static void main(String[] args) {
		
		int n=95379;
		int sum=0;
		int sum1=0;
		int prod=1;
		
		while(n!=0)
		{
			int d= n% 10;
			if (d%2!=0)
			{ 
				sum = sum +d;
				
			}
			
			else {
				sum=0;
			}
			
			if (d%2==0)
			{  
				sum1 = sum1 +d;
				
			}
			else {
				sum1=0;
			}
			
			prod = sum * sum1;
			
			n= n/10;
			
			
			
		}
		System.out.println("Discount on the bill is ="+prod);
	}

	
}
