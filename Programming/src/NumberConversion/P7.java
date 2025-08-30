package NumberConversion;

//WAP TO CONVERT OCTAL TO HEXADECIMAL

//WE NEED TO FIND OCTAL TO BINARY AND THEN BINARY TO DECIMAL

public class P7 
{
	static int d;
		public static int OctTODecimal()
		{
			int n=110;
			int sum =0;
			int base =1;
			
			while(n!=0)
			{
				int d= n % 10;
				sum =sum+ d *base;
				base = base *8;
				n = n/10;
				
				
			}
			
			return sum;
			
			
		}
		
		public static String DecimalToHexa()
		{
			int n=OctTODecimal();
			int base =16;
			String res="";
			
			while(n!=0)
			{
				d= n % base;
				
				if (d == 10) {
					res = "a" + res;
				}
				
				else if (d == 11) {
					res = "b" + res;
				}
				else if (d == 12) {
					res = "c" + res;
				}
				else if (d == 13) {
					res = "d" + res;
				}
				else if (d == 14) {
					res = "e" + res;
				}
				else if (d == 15) {
					res = "f" + res;
				}
				
				else {
					res = d + res;
				}
	
				n = n/base;
			}
			System.out.println(res);
			return res;
		}
		
		public static void main(String[] args) 
		{	
			OctTODecimal();
			DecimalToHexa();
			
			
			
		}


}
