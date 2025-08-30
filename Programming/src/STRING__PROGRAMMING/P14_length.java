package STRING__PROGRAMMING;

public class P14_length {

	public static void main(String[] args) {
		String s= "Takshal";
		
		int count=0;
		char[]  a= s.toCharArray();
		
		
		for (int i = 0; i < a.length; i++) {
			count++;
		}
		
		System.out.println(count);

	}

}
