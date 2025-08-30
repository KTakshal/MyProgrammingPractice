package ARRAY;

public class P5_prod_of_all_odd_element {

	public static void main(String[] args) {
		
		int prod=1;
		
		int a [] = {1,3,5,6,7};
		
		//To print data of array
				for(int i = 0; i< a.length; i++)
				{
					if (a[i] % 2 !=  0) 
					{
						prod = prod *  a[i];
					}
					
					
					
				}
				System.out.println("product of all the odd element of array is    =" + prod);
				

	}

}
