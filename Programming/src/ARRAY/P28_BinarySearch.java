package ARRAY;

public class P28_BinarySearch {

	public static void main(String[] args) {
		
		int [] a = {3,1,5,4,2};
		
		int search=4;
		
		int sp=0;
		int ep=a.length -1;
		int mid= (sp + ep)/2;
		
		while (sp<=ep) 
		{	
			if (search==a[mid])
			{
				System.out.println("element " +a[mid] + " fount at index " +mid   );
				break;
				
			}
			else if (search> a[mid])
			{
				sp=mid + 1;
				mid=(sp + ep)/2;
			}
			
			else if(search < a[mid]) 
			{
				ep=mid-1;
				mid=(sp + ep)/2;
			
			}
			
			
		}
		
		if (sp>ep) {
			System.out.println("Element is not present");
			
		}
		
		
		
		
		
		
		
		
		
	
		
	}

}
