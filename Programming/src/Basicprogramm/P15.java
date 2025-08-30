package Basicprogramm;
//Wap to seprate each digit from the s=number

public class P15 {
	public static void main(String[] args) {
		int n=278;
		while (n!=0)
		{
			int d=n%10;
			
			System.out.print (d + " ");
			n=n/10; 
		
		}
	}

}
