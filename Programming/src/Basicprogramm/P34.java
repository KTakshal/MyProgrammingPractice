package Basicprogramm;

//WAP to print count of armstrong number from 1 to 10000 



public class P34 {

	public static void main(String[] args) {
		
		int n= 1;
		
		for ( ; n <1000; n++) 
		{
			int temp=n;
			int temp1=n;
			 int sum=0;
			 int p= count(n);
			
			while (temp != 0) {
				int d= temp % 10;
				sum = sum + pow(d,p);
				temp=temp/10;
				
			}
			if (sum==temp1) {
				System.out.println(sum);
			}
			
		

		}
			
		}
		
		public static int pow(int a, int b) {
			
			int res=1;
			for (int i = 1; i <= b; i++) 
			{
				res=res *a;
				
			}
			
			return res ;

		}
		
		public static int count(int n) {
			int count=0;;
			while (n !=0 ) {
				int d=n%10;
				count++;
				n=n/10;
			}
			
			
			return count;

		}
		
		public static int  factorial(int a) {
			int n=a;
			int fact=1;
			for (int i = 1; i <= n; i++) 
			{
				fact=fact*i;
				
			}
			return fact;
			

		}

}
