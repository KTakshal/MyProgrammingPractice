package Basicprogramm;

//Wap to print the following series
//16 11 6 1 -4  1  6 11 16
//10 5 0 5 10

public class P28 {
	

	public static void main(String[] args) {
		 int n=10;
		 int temp=n;
		 int decrement=5;
		
		 System.out.print(n + " ");
		
		do  {
			
			n = n - decrement;
			System.out.print(n + " ");
		} while(n>0);
		
		do
		{
			n= n + decrement;
			System.out.print(n + " ");
		} while (n<temp);

	}

}
