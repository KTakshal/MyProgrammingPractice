package STRING__PROGRAMMING;

public class P11_UpperTOLOwer {

	public static void main(String[] args) {
		
		String str="WelComE13";
		
		char[]  a= str.toCharArray(); //RETURN TYPE OF TO CHAR ARRAY IS CHAR[].
		
		
		for (int i = 0; i < str.length(); i++) {
			
			if (a[i]<65) {
				break;
			}
			else if(a[i]>='a' && a[i]<='z')
			{
				a[i] = (char) (a[i] -32);
			}
			else {
				a[i] = (char) (a[i] +32);
			}
			
		}

		str= new String(a);
		System.out.println(str);
		
	}

}
