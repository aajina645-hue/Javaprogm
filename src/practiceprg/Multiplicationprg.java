package practiceprg;
import java.util.Scanner;

public class Multiplicationprg {

	public static void main(String[] args) {
		System.out.println("enter a number");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int i;
		for(i=0;i>=12;i++) {
			int mult=num*i;
			System.out.println(num + "*" + i + "=" + mult);
			
		}
		

	}

}
