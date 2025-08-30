package ARRAY;

//WAP TO FIND SUM OF DIAGONAL ELEMENTS OF MATRIX

public class P45_Diagonal_Array_Anotherway {

	public static void main(String[] args) {
		
		int [][] a = {{1,2,3},
				{4,5,6},
				{7,8,9}};
		int sum=0;

		for (int i = 0; i < a.length; i++) 
		{
			sum = a[i][i]+ sum;
		
		}
		System.out.println(sum);

	}

}
