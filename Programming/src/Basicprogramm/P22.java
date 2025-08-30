package Basicprogramm;

//To find  largest digit in a number doesnt matter negative or postitve


public class P22 {

	public static void main(String[] args) {
		int n =negTopos(-53267);
		int max=-9;
		
		while ( n!=0) {
			int d = n % 10;
			if (d > max) {
				max=d;
			}
			n = n/ 10;
		}
		System.out.println(max);
	}

	public static int negTopos(int n) {
	 return n < 0 ? (n* (-1)) : n;
		
	}
	
	

}