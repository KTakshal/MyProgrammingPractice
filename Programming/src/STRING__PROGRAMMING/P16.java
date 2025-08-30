package STRING__PROGRAMMING;

public class P16 {
//	1st task
	public static String vowels(String str)
	{
		char [] c= str.toCharArray();
		for (int i = 0; i < c.length; i++) {
			if(c[i]=='a' || c[i]=='e' || c[i]=='i' || c[i]=='o' || c[i]=='u')
			{
				c[i] = '%';
			}
			
		}
		return new String(c);
	}
	
//	2nd task
	public static String consonant(String str)
	{
		char [] c= str.toCharArray();
		for (int i = 0; i < c.length; i++) {
			if(c[i]!='a' && c[i]!='e' && c[i]!='i' && c[i]!='o' && c[i]!='u')
			{
				c[i] = '#';
			}
			
		}
		return new String(c);
	}
	
//	3rd task
	public static String uppercase(String str) {
		
		char [] c = str.toCharArray();
		for (int i = 0; i < c.length; i++) 
		{
			if (c[i] != 'a' && c[i]!='z') 
			{
				c[i] = (char) (c[i]-32);
			}
			
		}
		return new String (c);

	}
	
	

	public static void main(String[] args) {
		String str = "Meet me at the clock tower";
		
		String [] a = str.split(" ");
		
		for (int i = 0; i < a.length; i++) {
			int x = i % 3;
			
			if (x==0) {
				System.out.print(vowels(a[i]) + " ");
			}
			
			else if (x==1) {
				System.out.print(consonant(a[i]+ " "));
			}
			else if (x==2) {
				System.out.print(uppercase(a[i] + " "));
			} 
			
		}
		
		
		

	}

}
