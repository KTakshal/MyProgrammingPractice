package ARRAY;

import java.util.Arrays;

public class P21 {

	public static void main(String[] args) {
		int [] a = {1,4,2,5,8,7,6};
	
		System.out.println(a.length);
		
		for (int i = 0; i < a.length; i++) {
			for (int j = i+ 1; j < a.length; j++) {
				if (a[i]> a[j]) {
					int temp = a[i];
					a[i]= a[j];
					a[j]=temp;
				}
				
			}
		}
		System.out.println(Arrays.toString(a));
		
		for (int i = 0; i < a.length; i++) 
		{
			if (a[i] != i+1)
			{	
				System.out.println("Missing element found = " + (i+1));
				break;
				
				
			}
		}

	}

}
