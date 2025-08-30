package ARRAY;

public class P30_Repeated_Triplets {


	public static void main(String[] args) {
	 int a [] = {1,2,3,4,5};
	 
	 int k=5;
	 int sum =0;
	
	 
	 for (int j = 0; j < a.length; j++) 
	 {
		 for (int i = 0; i < a.length; i++) 
		 {
			 for (int l = 0 ; l < a.length; l++) 
			 {
				 sum=a[i]+a[j]+a[l];
				
				 if (sum==k) {
					 System.out.println(a[j]+ " "+a[i]+ " " + a[l]);
				}
				 
				 
				 
			}
	 
		}

		
	
	}
		
	}

}
