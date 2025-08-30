package STRING__PROGRAMMING;

public class TEST {

	public static void main(String[] args) {
		String t="takshal";
		String p="prajakta";
		
		String res1="";
		String res2="";
		int i=0;
		
		while (i<3) {
			res1= res1 + p.charAt(i);
			i++;
		}
		
		
		int j=t.length()-1;
		
		while (j>=t.length()-3) {
			res2 = t.charAt(j) + res2;
			j--;
		}
	
		
System.out.println(res1+"" +res2);
	}

}
