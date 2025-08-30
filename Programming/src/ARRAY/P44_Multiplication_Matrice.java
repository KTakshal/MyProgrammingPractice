package ARRAY;

public class P44_Multiplication_Matrice {

	public static void main(String[] args) {
		int [][] a = {{1,2,3},
				{4,5,6},
				{7,8,9}};
		int [][] b = {{1,3},
				{2,3},
				{1,0}};
		
		int [] [] c= new int [a.length][b[0].length];
	
		
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < b[i].length; j++) {
				int sum=0;
				for (int k = 0; k < a[i].length; k++) {
					
					sum = a[i][k]* b[k][j] +sum;
				}
				c[i][j]=sum;
			}
		}
		
		for (int i = 0; i < c.length; i++) {
			for (int j = 0; j < c[i].length; j++) {
				System.out.print(c[i][j]+  " ");
			}
			System.out.println();
			
		}

	}

}
