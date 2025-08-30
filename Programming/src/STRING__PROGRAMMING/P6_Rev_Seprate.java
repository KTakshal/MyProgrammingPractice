package STRING__PROGRAMMING;

public class P6_Rev_Seprate {

	public static void main(String[] args) {
		String s= "tiger";
		String j="";
		
		for (int i = s.length()-1; i>=0; i--) 
		{
		
			if (i == s.length()-3) {
				break;
			}
			
			j = j + s.charAt(i) + " ";
		}
		
		System.out.println(j);
		
	}

}


// ANOTHER WAY

//String s= "tiger";
//int i =s.length()-1;
//String res= str.charAt(i-1) + " " + str.charAt(i-2);
//System.out.println(res);

