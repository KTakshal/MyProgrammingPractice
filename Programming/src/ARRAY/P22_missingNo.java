package ARRAY;

public class P22_missingNo {

	public static void main(String[] args) {
	
		int [] a = {1,4,2,5,8,7,6};
		
		int n=a.length +1;
		int sum=(n*(n+1))/2; 
	
		int sum2=0;
		for (int i = 0; i < a.length; i++) {
			sum2 = sum2 +a[i];
		}
		System.out.println("Missing number found = " +(sum-sum2));
	}

}
