package Basicprogramm;

//WAP to find sum of all the even number in the range of 1-10

public class P3 {
	

	public static void main(String[] args) {
		int sum=0;
		
		for(int i=1;i<=10;i++)
		{
			if (i%2==0) {
				System.out.println(i);
				sum = sum+i;
				
			}
			
		}
		System.out.println("-----------------");
		
		System.out.println(sum);
		

	}

}
