package Arrayprg;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a string");
	        String st = sc.next();

	       String rev="";

	        for (int i = st.length() - 1; i >= 0; i--) {
	        	rev=rev+st.charAt(i);
	            
	        }
	        System.out.print("reverse string="+rev);
	        if(rev.equals(st)) {
	        	System.out.println("palindrome");
	        	
	        }
	        else {
	        	System.out.println("not palindrome");
	        }
	    }

	}


