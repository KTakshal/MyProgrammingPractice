package Basicprogramm;
//Wap to find product of all the  odd digits in number 
public class P18 {
	
	public static void main(String[] args) {
		
		int n=4567;
		int prod=1;
		
		while(n!=0)
		{
			int d= n% 10;
			if (d%2!=0)
			{  prod =prod*d;
				
				
			}
			n= n/10;
			
		}
		System.out.println(prod);
		
	}
	
	
	

}
