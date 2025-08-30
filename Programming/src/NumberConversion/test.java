package NumberConversion;

public class test {

	public static void main(String[] args) {
		
		int n=27;
		int base =16;
		String  res = "";
		
		while(n!=0)
		{
			int d= n % base;
			
			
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
	

	}

}







///BINARY TO DECIMAL 


//int n=1110;
//int sum=0;
//int base=1;
//
//while(n != 0)
//{
//	int d= n % 10;
//	sum = sum + d*base;
//	base = base *2;
//	n = n/10;
//	
//}
//System.out.println(sum);
////System.out.println(0111);//OCTAL VERIFICATION
//System.out.println(0B1110);//BINARY VERIFICATION