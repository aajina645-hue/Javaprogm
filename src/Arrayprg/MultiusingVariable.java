package Arrayprg;

import java.util.Scanner;

public class MultiusingVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			System.out.println("enter row and column size");
			Scanner sc=new Scanner(System.in);
			int row=sc.nextInt();
			int column=sc.nextInt();
			String[][] ar=new String[row][column];
			System.out.println("enter string");
			for(int i=0;i<row;i++) {
				for(int j=0;j<column;j++) {
					ar[i][j]=sc.next();
				}
			}
			System.out.println("enter String");
			for(int i=0;i<row;i++) {
				for(int j=0;j<column;j++) {
					System.out.print(ar[i][j]+"");
					
				}
				System.out.println();
			}
		
			

		


	}
	}


