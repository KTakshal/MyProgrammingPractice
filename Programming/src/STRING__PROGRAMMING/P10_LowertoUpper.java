package STRING__PROGRAMMING;

public class P10_LowertoUpper {

	public static void main(String[] args) {
		
		String str="Apple 123";
		
		char[]  a= str.toCharArray(); //RETURN TYPE OF TO CHAR ARRAY IS CHAR[].
		
		System.out.println(a);
		
		
		for (int i = 0; i < str.length(); i++) {
			if(a[i]>='a' && a[i]<='z')
			{
				a[i] = (char) (a[i] -32);
			}
			
		}

		str= new String(a);
		System.out.println(str);
		
	}

}
