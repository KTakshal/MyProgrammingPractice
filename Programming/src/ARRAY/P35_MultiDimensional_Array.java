package ARRAY;

//USING ARRAY LITERAL
//SYNTAX
//datatype [][] variable = {{val1,val2,...},{val1,val2,...},...};


import java.util.Arrays;

public class P35_MultiDimensional_Array {

	public static void main(String[] args) {
		
		int [][] a = {{10,20,30,40,50},{1,2,3,4,5},{11,12,13}};
		
		
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.print(a[i][j] + " " );
			}
		}
	}

}
