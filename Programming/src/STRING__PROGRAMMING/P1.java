package STRING__PROGRAMMING;

public class P1 {
	public static void main(String[] args) {
		String s= "Wel come ";
		
		//CHARAT RETURN TYPE IS CHAR
		System.out.println(s.charAt(0));
		System.out.println(s.charAt(3));
		System.out.println(s.charAt(6));
		
		
		// length method --  Retrun type is int 
		
		System.out.println(s.length());
		
		//equals(String str) -- return type is boolean , 
//		used to compare Strings data and return true if both are same.
		
		//equalsIgnoreCase(String str) -- return type is boolean , 
//		used to compare Strings data and return true if both are same.
//		This method doesnot checks for the case.
		
		
		//split method - return type is String Array 
//		used to break the string based on the given string and store in String array
		
		String [] a = s.split(" ")	;
		System.out.println(a[0]);
	
	}

}
