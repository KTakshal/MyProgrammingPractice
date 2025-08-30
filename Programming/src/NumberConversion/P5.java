package NumberConversion;

//WAP TO CONVERT DECIMAL TO HEXADECIMAL

public class P5 {
	static int d;
		public static void main(String[] args) {
			int n=27;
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
		}

}
