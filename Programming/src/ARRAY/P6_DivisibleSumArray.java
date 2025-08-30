package ARRAY;

public class P6_DivisibleSumArray {

	public static void main(String[] args) {
		int dec =1;
		int sum=0;
		
		int a [] = {6,37,55,61,7};
		//            1,1,1,1=4
		
		for(int i = 0; i< a.length; i++)
		{
			int rem= a[i]%6;
			sum = sum + rem;
			
			
		}
		System.out.println(sum);

	}

}
