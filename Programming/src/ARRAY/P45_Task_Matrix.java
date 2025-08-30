package ARRAY;

public class P45_Task_Matrix {

	public static void main(String[] args) {
		
		int RN=0;
		int CN=0;
		int sum=0;
		int sum1=0;
		int search=5;
		boolean b = false;
		
		int [][] a = {{11,22,33},
				{44,55,66},
				{77,88,99}};
		
		
		
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
			
				if (search==a[i][j])
					{		
					RN=i;
					CN=j;
					sum = RN + CN;
					}
				
			}
			
		}
		
		if (sum %2==0) {
			System.out.println("It is even sum");
		}
		else{
			System.out.println("It is odd sum");
		}
		
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				if (sum %2==0) {
					b=true;
					if (a[i][j]%2==0) {
						while (a[i][j]!=0) {
							int d = a[i][j]%10;
							sum1=sum1+d;
							a[i][j]=a[i][j]/10;
						}
					}
					
				}
				
				
				
				else if (sum % 2!=0) {
					if (b==false) {
						if (a[i][j]%2==0) {
							while (a[i][j]!=0) {
								int d = a[i][j]%10;
								sum1=sum+d;
								a[i][j]=a[i][j]/10;
							}
						}
						
					}
					
				}
				
			}
		}
		System.out.println(sum1);
		
		
	}

}
