package STRING__PROGRAMMING;

import java.util.Arrays;
import java.util.Iterator;

public class P7_Swap_string_word {

	public static void main(String[] args) {
		String s= "welcome to NSP";
		
		String [] a = s.split(" ");
		
		
		
		
		System.out.println(a.length);
		
//		System.out.println(""+a[a.length-1] + " " + a[a.length-2] + " " + a[a.length-3]);
		
		for (int i = a.length-1; i >=0; i--) {
			System.out.print(a[i] + " ");
			
		}

	}

}
