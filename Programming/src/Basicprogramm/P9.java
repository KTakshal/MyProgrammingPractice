package Basicprogramm;

//wap to find sum of all the factors of num 

public class P9 {

	public static void main(String[] args) {
		int n=6;
		int sum=0;
		for(int i=1;i<=n;i++)
		{
			if (n % i == 0) 
			{
				System.out.println(i);
				sum =sum+i;
				
			}
		}
		System.out.println("++++++++++++++++");
		System.out.println("sum of all factors==" +sum);

	}


}
