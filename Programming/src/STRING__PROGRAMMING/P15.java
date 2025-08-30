package STRING__PROGRAMMING;

import java.util.Iterator;

public class P15 {

	public static void main(String[] args) {
		String s= "where are you";
		
		String [] a = s.split(" ");
		
		
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length(); j++) {
				char c []= s.toCharArray();
				if (c[j]>='a' && c[j]<='z' && j == 0) {
					c[j]= (char) (c[j]-32);
				}
				s = new String(c);	
			}
			
			
		}
		System.out.println(s + " ");
//		for (String s : a) {
//			char [] c = s.toCharArray();
//			if (c[0]>='a' && c[0] <='z') 
//			{
//				c[0] = (char) (c[0]-32);
//				
//			}
//			s = new String(c);
//			System.out.println(s+ " ");
//			
//		}
		
				
			}
	

	}
