package ARRAY;


public class P29_Triplets_of_sum {

	public static void main(String[] args) {
	 int a [] = {1,2,3,4,5};
	 
	 int k=9;
	 int sum =0;
	
	 
	 for (int j = 0; j < a.length; j++) 
	 {
		 for (int i = j+1; i < a.length; i++) 
		 {
			 for (int l = i+1 ; l < a.length; l++) 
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
