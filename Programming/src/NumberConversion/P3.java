package NumberConversion;
//DECIMAL TO BINARY
class P3
{ static int d;
	public static void main(String[] args) {
		int n=72;
		int base =2;
		String res= "";
		
		while(n!=0)
		{
			d= n % base;
			res = d + res;
			n = n/base;
		
		}
		System.out.println(res);
	}
}


