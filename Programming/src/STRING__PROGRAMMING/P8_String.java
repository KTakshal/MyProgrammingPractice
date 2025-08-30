package STRING__PROGRAMMING;

public class P8_String {

	public static void main(String[] args) {
		
		String str = "welcome to NSP";

		String [] a = str.split(" ");
		
		for (int i = 0; i < a.length; i++) {
			System.out.print(reverse(a[i]) + " " );
		}
		
		
	}
	public static String reverse(String str) {
		String rev="";
		
		for (int i = str.length()-1;  i>=0; i--) {
			rev =rev +str.charAt(i);
		}
		
		return rev ;

	}
}
