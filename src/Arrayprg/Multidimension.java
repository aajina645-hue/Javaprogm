package Arrayprg;

import java.util.Scanner;

public class Multidimension {

	public static void main(String[] args) {
		System.out.println("enter row and column size");
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int column=sc.nextInt();
		int[][] ar=new int[row][column];
		System.out.println("enter numbers");
		for(int i=0;i<row;i++) {
			for(int j=0;j<column;j++) {
				ar[i][j]=sc.nextInt();
			}
		}
		System.out.println("enter numbers");
		for(int i=0;i<row;i++) {
			for(int j=0;j<column;j++) {
				System.out.print(ar[i][j]+"");
				
			}
			System.out.println();
		}
		

	}

}
