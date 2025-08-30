package ARRAY;
//ANOTHER WAY TO FIND THE SMALLESTNUM IN AN ARRAY




public class P9_SmallestNumArray {

	public static void main(String[] args) {
		int a [] = {-6,-37,55,-7,61,89};
		int small=Integer.MAX_VALUE;
		for(int i = 0; i< a.length; i++)
		{
		if (a[i] < small) 
		{
		small = a[i];
		}
		}
		System.out.println(small);

	}

}
