package NumberConversion;
//decimal to octal


class P4
{ static int d;
	public static void main(String[] args) {
		int n=72;
		int base =8;
		String res="";
		
		while(n!=0)
		{
			d= n % base;
			
			res = d + res;

			
			n = n/base;
		}
		System.out.println(res);
	}
}
