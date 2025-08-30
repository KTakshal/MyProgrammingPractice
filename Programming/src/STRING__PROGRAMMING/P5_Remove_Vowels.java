package STRING__PROGRAMMING;

import java.util.Iterator;

public class P5_Remove_Vowels {

	public static void main(String[] args) {
		
		String s = "education";
		String res="";
		
		for (int i = 0; i < s.length(); i++) 
		{
			char ch = s.charAt(i);
			if (ch!='a' && ch!='e' && ch!='o' && ch!='i' && ch!='u') {
				res = res + ch;
			}
			
			
		}
		System.out.println(res);
		
	

	}

}
