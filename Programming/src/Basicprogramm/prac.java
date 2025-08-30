package Basicprogramm;

//WAP to find sum of all the num digits of number until sum digits value become single digts
//456=15=6

public class prac {
	int n = 456;
	int sum=0;
	
	public void CountSumNo(int sum)
	{
		int count =0;
		while(sum>0)
		{
			count++;
			sum = sum /10;
		}
		
		if (count>1) {
			n=sum;
			CalculateSum(n);
		}
		
		else {
			System.out.println(n);
		}
	
		
	}
	
	public void CalculateSum(int n)
	{
		while (n>0)
		{
			int d= n % 10;
			sum = sum + d;
			n = n /10;
		}
		CountSumNo(sum);
		
	}
	
	public static void main(String[] args) {
	
	}

}
