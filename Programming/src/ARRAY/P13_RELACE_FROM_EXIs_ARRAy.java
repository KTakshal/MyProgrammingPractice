package ARRAY;

//WAP TO REPLACE A VALUE UINSIDE ARRAY

public class P13_RELACE_FROM_EXIs_ARRAy {
	
	public static int[] update(int [] a, int element, int index) {
		
		if (index<0 || index>a.length) 
		{
			System.out.println("Invalid number");
			return a;
		}

		a[index]=element;
		
		
		return a;
	}

	public static void main(String[] args) 
	
	{
		
		int [] a = {11,12,13};

		a = update(a,15,1);
		
		
		
		
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
		
		
		

	}
}
