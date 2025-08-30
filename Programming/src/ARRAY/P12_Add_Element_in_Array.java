package ARRAY;
//WAP TO ADD ELEMENT IN AN ARRAY
public class P12_Add_Element_in_Array 
{
	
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

	public static void main(String[] args) 
	
	{
		
		int [] a = {11,12,13};
		a = add(a,9,0);//Adding a value 9 at index position zero
//		a= add(a,15,2);
//		a= add(a,20,9);
		
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
		
		
		

	}

}
