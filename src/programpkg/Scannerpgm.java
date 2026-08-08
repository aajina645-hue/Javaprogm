package programpkg;
import java.util.Scanner;

public class Scannerpgm {

	public static void main(String[] args) {
		System.out.println("Enter 2 numbers");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int sum=a+b;
		System.out.println("sum="+sum);
		
		System.out.println("enter a string");
		String st=sc.next();
		System.out.println(st);

	}

}
