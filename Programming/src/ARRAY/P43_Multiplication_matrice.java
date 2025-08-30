package ARRAY;

import java.util.Arrays;

public class P43_Multiplication_matrice {

	public static void main(String[] args) {
		int [][] a = {{1,2,3},
				{4,5,6},
				{7,8,9}};
		int [][] b = {{1,3,1},
				{2,0,1},
				{0,0,1}};
		
		int [] [] c= new int [3][3];
	
		
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				int sum=0;
				for (int k = 0; k < a[i].length; k++) {
					
					sum = a[i][k]* b[k][j] +sum;
				}
				c[i][j]=sum;
			}
		}
		
		for (int i = 0; i < c.length; i++) {
			for (int j = 0; j < c.length; j++) {
				System.out.print(c[i][j]+  " ");
			}
			System.out.println();
			
		}

	}

}
