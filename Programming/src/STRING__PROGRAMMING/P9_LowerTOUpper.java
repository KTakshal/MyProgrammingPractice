package STRING__PROGRAMMING;
//LOWERCASE CHAR INTO UPPERCASE

public class P9_LowerTOUpper {

	public static void main(String[] args) {
		
		String s="APPLE";
		char[]  a= s.toCharArray(); //RETURN TYPE OF TO CHAR ARRAY IS CHAR[].
		
		
		for (int i = 0; i < s.length(); i++) {
			System.out.print( (char) (a[i]+32) + "");
		}
		

	}

}
