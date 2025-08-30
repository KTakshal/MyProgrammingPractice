package Basicprogramm;

import java.util.Iterator;

public class Try {
	
	public static void main(String[] args) {
	
	recurssion(0,1);

	}
	
	public static void recurssion(int n,int a) {
		int sum =0;
		System.out.println(n);
		sum= sum + a + n;
		System.out.println(sum);
		n= n+ a;
		recurssion(n,a);

	}
	

}
