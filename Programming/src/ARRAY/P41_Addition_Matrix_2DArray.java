package ARRAY;

//WAP to find addition of 2 arrays {matrices)

public class P41_Addition_Matrix_2DArray {

	public static void main(String[] args) {
		int [][] a = {{1,2,3},
						{4,5,6},
						{7,8,9}};
		int [][] b = {{1,2,1},
						{1,0,1},
						{0,0,1}};
		
		int [][] c= new int[3][3]; //CREATING NEW ARRAY TO STORE ADDITION of a and b array
		
		
		
		for (int i = 0; i < a.length; i++) 
		{
			for (int j = 0; j < c[i].length; j++) 
			{
				c[i][j] = a[i][j]+b[i][j];
				
				System.out.print(c[i][j] + " ");
			}
			System.out.println();
		}


	}

}
