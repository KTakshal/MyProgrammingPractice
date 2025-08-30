package Basicprogramm;
//Wap to find sum of all the digits
public class P17 {
	public static void main(String[] args) {
		int n= 2167;
		int sum=0;
		while (n!=0)
		{
			int d = n % 10;
			sum = sum + d;
			n= n/10;
		}
		
		System.out.println(sum);
		
	}

}
