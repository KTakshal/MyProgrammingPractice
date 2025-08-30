package Basicprogramm;

//Wap to find 1 to 10000  strong numbers
public class P32 {

	public static int factorial(int d) {
		int fact = 1;
		for (int i = 1; i <= d; i++) {
			fact = fact * i;
			// loop will execute d times

		}
		return fact;

	}

	public static void main(String[] args) 
	{

		for (int n = 1; n <= 10000; n++) 
		{
			int temp = n;
			int sum = 0;
			while (temp != 0) {

				int d = temp % 10;
				sum = sum + factorial(d);
				temp = temp / 10;
			}
			if (n == sum) {
				System.out.println(sum);
			}
		}

	}

}
