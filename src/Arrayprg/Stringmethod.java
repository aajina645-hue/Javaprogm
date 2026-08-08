package Arrayprg;

public class Stringmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="hi welcome";
		String s2="hello";
		String s3="Hello";
		//concat
		System.out.println(s1+s2);
		System.out.println(1+2+s1+3+4);
		//equals
		System.out.println(s2.equals(s3));//false
		System.out.println(s2.equalsIgnoreCase(s3));
		//contains
		System.out.println(s1.contains("welcome"));
		//touppercase and tolowercase
		System.out.println(s2.toUpperCase());
		System.out.println(s2.toLowerCase());
		//Startwith() and endwith()
		System.out.println(s1.startsWith("hi"));
		System.out.println(s2.endsWith("welcome"));
		//length
		System.out.println(s2.length());
		//trim
		System.out.println(s3);
		
		
		
		
	}

}
