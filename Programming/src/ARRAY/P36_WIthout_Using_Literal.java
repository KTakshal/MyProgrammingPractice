package ARRAY;

//USING new keyword
//SYNTAX
//datatype [][] variable = new datatype[size of outer array][Size of inner array];

//if the size of all inner arrayn are different then it is called as jagged array


public class P36_WIthout_Using_Literal {

		
		public static void main(String[] args) 
		{
			
			int [][] b = new int[4][3];
			for (int i = 0; i < b.length; i++) {
			
				System.out.println(b[i].length);
				
				
			}
			
			int [][] a = new int[4][];//Jagged array
			a[0]=new int [3];
			a[1]=new int [4];
			
			a[1]= new int[5];
			a[3] = new int[2];
			
			
			for (int i = 0; i < a.length; i++) 
			{
				
				System.out.println(a[i].length);
			}
			}
	

	

}
