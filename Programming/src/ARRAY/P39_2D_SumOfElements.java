package ARRAY;

public class P39_2D_SumOfElements {

	public static void main(String[] args) {
		int sum=0;
		int [][] a = {{10,20,30,40,50},{1,2,3,4,5},{11,12,13}};
		
		
			for (int i = 0; i < a.length; i++) 
			{
				for (int j = 0; j < a[i].length; j++) 
				{
					sum = sum + a[i][j];
				}
			}
		
		System.out.println(sum);

	}

}
