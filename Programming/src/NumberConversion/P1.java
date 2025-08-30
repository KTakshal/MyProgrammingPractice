package NumberConversion;

//WAP TO CONVERT BINARY TO DECIMAL

//Binary to decimal 
//Binary number =1110
//1* 2(power 3) + 1 * 2(power 2) + 1 * 2(power 1) + 0 * 2(power 0) 
// 1*8 + 1 * 4 + 1 *2 + 0*1 = 14

//OCTAL TO DECIMAL 
//octal number is =110
//then , 1 * 64 + 1 *8 + 1*0=72 (decimal num)

public class P1 {
	
	public static void main(String[] args)
	{
		int n=1010;
		int sum =0;
		int base =1;
		
		while(n!=0)
		{
			int d= n % 10;
			sum =sum+ d *base;
			base = base *2;
			n = n/10;
			
			
		}
		System.out.println(sum);
		
	}
	
	
	

}
