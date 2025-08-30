package STRING__PROGRAMMING;

public class P4_Palindrome {

	public static void main(String[] args) {
		
		String str = "Nayan ";
		String rev="";
		
		str=str.trim(); //TO REMOVE SOME EXTRA SPACE IF PRESENT ANY
		System.out.println(str);
		for (int i = str.length() -1 ; i >=0; i--) 
		{
			rev= rev + str.charAt(i); //TO REVERSE A STRING
		}
		
		System.out.println(rev);
		
		if (str.equalsIgnoreCase(rev)) // TO IGNORE SMALL AND CAPTIAL LETTERS 
			{
			
			System.out.println("It is a Palindrome");
		}
		
		else {
			System.out.println("It is not a palindrome");
		}

	}

}
