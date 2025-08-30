package Basicprogramm;

//To find largest digit in a number


public class P21 {

	public static void main(String[] args) {
		int n =3242;
		int max=0;
		
		while ( n!=0) {
			int d = n % 10;
			if (d > max) {
				max=d;
			}
		}
		System.out.println(max);

	}

}