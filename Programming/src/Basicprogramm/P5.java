package Basicprogramm;
//WAP to find factorial of number
public class P5 {
	

	public static void main(String[] args) {
		int n=6;
		int fact =1;
		
		for (int i=1;i<=n;i++)
		{
			fact = fact*i;
		}
		
		System.out.println(fact);

	}

}
