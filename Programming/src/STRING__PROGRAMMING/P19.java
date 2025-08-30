package STRING__PROGRAMMING;

public class P19 {

	public static void main(String[] args) {
		String s1 = "cat";
		String s2 ="act";
		
		
		if (s1.length() == s2.length()) {
			char[] c1 = s1.toCharArray();
			char [] c2 = s2.toCharArray();
			sort(c1);
			sort(c2);
			boolean b = true;
			
			for (int i = 0; i < c2.length; i++) {
				if (c1[i] != c2[i]) {
					b= false;
					break;
				}
				
			}
			
			if (b) {
				System.out.println("It is an anagram");
			}
			else {
				System.out.println("it is not an anagram");
			}
			
			
		}
		else {
			System.out.println("BOTH STRINGS ARE NOT AN ANARGRAM");
		}

	}
	
	public static void sort(char [ ]c)
	{
		for (int i = 0; i < c.length; i++) {
			for (int j = i+1; j < c.length; j++) {
				if (c[i]>c[j]) {
					char temp = c[i];
					c[i]=c[j];
					c[j]=temp;
				}
			}
		}
		
	}
	
	

}
