package Basicprogramm;

//WAP TO FIND NIVEN NUMBER FROM RANGE TAKEN BY USER

import java.util.Scanner;

public class P26 {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int i=1;i <=t; i++)
		{
			int a = sc.nextInt();
			int b=sc.nextInt();
			int count = 0;
			for( ; a<=b; a++)
			{
				int temp = a;
				int sum=0;
				while(temp!=0)
				{
					int d= temp % 10;
					sum = sum +d;
					temp = temp /10;
					
				}
				if (a % sum ==0)
				{
					count ++;
					
				}
			}
			System.out.println(count);
		}
		
		
	}

}