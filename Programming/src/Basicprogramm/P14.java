package Basicprogramm;
//WAp to swap 2 variable without using 3rd vairable 
public class P14 {
	
	

	public static void main(String[] args) {
		
		//BY USING #3rd variable
		
		
//		int a=3;
//		int b=5;
//		int c;
//		
//		System.out.println("Before swapping");
//		
//		System.out.println("a==" +a);
//		System.out.println("b==" +b);
//		
//		
//		c=a;
//		a=b;
//		b=c;
//		
//		System.out.println("After swapping");
//		System.out.println("a==" +a);
//		System.out.println("b==" +b);
		
		int a=3;
		int b=5;
		
		System.out.println("Before swapping");
	
		System.out.println("a==" +a);
		System.out.println("b==" +b);
		
		
		a= a+b;
		b= a-b;
		a=a-b;
		
		System.out.println("After swapping");
		System.out.println("a==" +a);
		System.out.println("b==" +b);
		
		
		
		
		
	}

}
