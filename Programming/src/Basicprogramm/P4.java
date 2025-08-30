package Basicprogramm;

public class P4 {

	public static void main(String[] args) {
		int prod=1;
		
		for (int i=1;i<=20;i++)
		{
			if (i%3==0) {
				System.out.println(i);
				prod=prod*i;
				
			}
		}
		System.out.println("---------------------");
		System.out.println("Product of numb divisible by 3 in range 1 to 20 " +prod);

	}

}
