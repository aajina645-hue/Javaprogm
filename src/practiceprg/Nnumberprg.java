package practiceprg;
import java.util.Scanner;

public class Nnumberprg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enetr numbers");
		int n=sc.nextInt();
		
		int a=0,b=1,c;
		
		for(int i=0;i<=n;i++) {
			
			c=a+b;
			a=b;
			b=c;
		
			
			System.out.println(c);	
		}
		
		

	}

}
