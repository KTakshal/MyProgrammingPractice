package ARRAY;

public class P14_Read_Array {

	public static void main(String[] args) {
		
		int [] a = {}; 
	
		a= add(a,32,0);
		a= add(a,22,0);
		a= add(a,23,0);
		a= add(a,2,0);
		read(a);
		
		
		a= update(a,1,0);
		read(a);

	}
	//READ VALA LOGIC STARTS HERE
	
	public static void read(int a []) 
	{
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]+ " ");
		}
		System.out.println();
		

	}//READ LOGIC ENDS HERE
	
	
	public static int[] update(int [] a, int element, int index) {
		
		if (index<0 || index>a.length) 
		{
			System.out.println("Invalid number");
			return a;
		}

		a[index]=element;
		
		
		return a;
	}

	public static int [] add(int[]a,int element,int index)
	{
		if (index<0 || index>a.length) 
		{
			System.out.println("Invalid number");
			return a;
		}
		
		int [] b = new int[a.length+1];
		b[index] = element;
		for (int i = 0; i < a.length; i++) 
		{	
			if (i < index)
			{	
				b[i] = a[i];
				
			}
			else
			{
				b[i+1]= a[i];
				
			}
			
		}
		return b;
	}
}
