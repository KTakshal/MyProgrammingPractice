package Basicprogramm;

//To find -ve largest digit in a number


public class P20 {

	public static void main(String[] args) {
		int n =-53267;
		int max=-9;
		
		while ( n!=0) {
			int d = n % 10;
			if (d > max) {
				max=d;
			}
			n = n/ 10;
		}
		
		if (max < 0) {
			max= max*(-1);
		}
		
		else 
		{
			max = max *1;
		}
		
		
		System.out.println(max);
		

	}

}