package Arrayprg;

import java.util.Scanner;

public class Comparestring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter first string: ");
		        String str1 = sc.nextLine();

		        System.out.print("Enter second string: ");
		        String str2 = sc.nextLine();

		        if(str1.equals(str2)) {
		            System.out.println("Strings are equal");
		        } else {
		            System.out.println("Strings are not equal");
		        }
		    }
		

	

}
