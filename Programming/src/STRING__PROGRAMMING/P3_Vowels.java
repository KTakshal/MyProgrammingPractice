package STRING__PROGRAMMING;

import java.nio.file.spi.FileSystemProvider;

public class P3_Vowels {

	public static void main(String[] args) {
	
		String str = "tak shal";
		int count =0;
		int space=0;
		
		boolean b=false;
		boolean c=false;
		for (int i = 0; i < str.length(); i++) 
		{
			
			if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i)== 'i' || str.charAt(i) =='o' || str.charAt(i)=='u') {
				b=true;
				count++;
				
				
			}
			else if (str.charAt(i) == ' ' ) {
				c=true;
				space++;
				
			}
			
			
		
		}
		
//		if (b = true ) {
//			System.out.println( count + " Vowel present ");
//		}
		 if (c = true) {
			System.out.println( space + " Spaces present"  );
		}
		else {
			System.out.println("Vowel is not present in string");
		}

	}

}
