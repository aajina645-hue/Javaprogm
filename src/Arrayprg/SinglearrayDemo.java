package Arrayprg;

import java.util.Scanner;

public class SinglearrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a=new int[4];
		System.out.println("enter number");
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<4;i++) {
			a[i]=sc.nextInt();
			
		}
		System.out.println("entered numbers =");
		for(int i=0;i<4;i++) {
			System.out.println(a[i]);
		}
		

	}

}
