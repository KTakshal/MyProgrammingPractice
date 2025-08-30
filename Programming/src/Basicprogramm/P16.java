package Basicprogramm;
//WAP to find all the even digit from the number 
public class P16 {
	
	public static void main(String[] args) {
		int n=6234;
		while (n!=0)
		{
			int d=n % 10;
			
			if (d % 2 == 0) {
				System.out.println(d);
			}
			
			n=n/10;
			
			
		}
	}

}
