package NumberConversion;

//WAP TO CONVERT OCTAL TO DECIMAL



public class P6 {
	static int d;
	public static int OctTOBinary()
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
		System.out.println(sum);
		
		return sum;
		
		
	}

	public static void main(String[] args)
	{
		int n=OctTOBinary();
		int base =2;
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


