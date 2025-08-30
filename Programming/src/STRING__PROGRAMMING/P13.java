package STRING__PROGRAMMING;

public class P13 {

	public static void main(String[] args) {
		
		String str = "1B2ANG3AL4ORE";
		String b="";
		int count=0;
		int sum=0;
		
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i)>='0' && str.charAt(i)<='9' ) 
			{
			
				int a = str.charAt(i);
				
				sum = sum + (a-48); //ANOTHER WAY
//				sum = sum + (a-'0);
				
				
			}
			
			else if (str.charAt(i)>='A' && str.charAt(i)<='z') {
				count++;
				b = b + str.charAt(i);
				
			}
			
		}
		System.out.println(count + "" +b + "" + sum);

	}

}
