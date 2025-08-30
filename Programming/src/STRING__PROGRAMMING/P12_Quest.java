package STRING__PROGRAMMING;

public class P12_Quest {

public static void main(String[] args) {
		
		String str="aa abc@ sad$ hsagd^";
		int count=0;
	
		
		for (int i = 0; i < str.length(); i++) {
			char c=str.charAt(i);
			
			if (!(c >= 'A' && c<='Z') && !(c >='a' && c<='z') && !(c>='0' && c<='9') && c!= ' ') {
				count ++;
			}
			
			else
			{
				continue;
			}
			
		}
		System.out.println(count);
		
	}

}
