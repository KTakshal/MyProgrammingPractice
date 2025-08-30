package Basicprogramm;

//WAP to find sum of all the num digits of number until sum digits value become single digts

public class P23 {

	public static void main(String[] args) {
		int n =854;
		int sum =0;
		int d=0;
		 int sum1=0;
		
		while ( n!=0) {
			d = n % 10;
			
		   sum = sum +d;
		   n = n/ 10;
		   
	
		}
		
		System.out.println(sum);
		
		
		while (sum > 9 ) {
			   d = sum % 10; //% means it will give reminder 
//			   System.out.println("Reminder= " +d); --- it
			  
			   sum = sum / 10; // / division means it will give quotient
//			   System.out.println("Quotient =" +sum);
			  sum1 = sum +d;
			  
		}

		System.out.println(sum1);
	
		}

}



//public static void main(String[] args) {
//	int n =854;
//	int sum =0;
//	int d=0;
//	 int sum1=0;
//	
//	while ( n!=0 || sum >9) {
//		
//		if (n==0) {
//			n=sum;
//			sum=0;
//		}
//		
//		d = n % 10;
//	   sum = sum +d;
//	   n = n/ 10;
//
//	}
//	System.out.println(sum);
//}


