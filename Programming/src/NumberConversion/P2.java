package NumberConversion;

//WAP TO CONVERT Octal TO DECIMAL

public class P2 {


		public static void main(String[] args)
		{
			int n=110;
			int sum =0;
			int base =1;
			
			while(n!=0)
			{
				int d= n % 10;
				sum =sum+ d *base;
				base = base *8;
				n = n/10;
				
				
			}
			System.out.println(sum);
			System.out.println(0110);
			
		}


}
