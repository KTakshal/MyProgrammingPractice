package STRING__PROGRAMMING;

//WAP TO REVERSE THE STRING WITHOUT USING INBUILT  METHODS

import java.util.Iterator;

public class P2_Reverse_String {

	public static void main(String[] args) {
		
		String str = "Welcome Takshal";
		String rev="";
		
		
		
		for (int i = str.length() -1 ; i >=0; i--) 
		{
			rev= rev + str.charAt(i) ;
		}
		
		System.out.println(rev);
	}

}
