package Basicprogramm;
//WAP  to find the factors of a number

public class P8 {

	public static void main(String[] args) {
		int n=37;
		for(int i=1;i<=n;i++)
		{
			if (n % i == 0) 
			{
				System.out.println(i);
				
			}
		}

	}

}
