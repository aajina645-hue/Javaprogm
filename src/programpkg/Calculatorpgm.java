package programpkg;
import java.util.Scanner;

public class Calculatorpgm {

	public static void main(String[] args) {
		
		System.out.println("enter 2 numbers");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println(" choose operation");
		System.out.println("1.Addition");
		System.out.println("2.subtraction");
		System.out.println("3.multiplication");
		System.out.println("4.division");
		int operation=sc.nextInt();
		switch(operation) {
		case 1:
			System.out.println("sum ="+(a+b));
			break;
		case 2:
			System.out.println("sub ="+(a-b));
			break;
		case 3:
			System.out.println("multi ="+(a+b));
			break;
		case 4:
			System.out.println("div ="+(a+b));
			break;
	
		default:
             System.out.println("Invalid Choice");
		
		
		}
	
	

	}

}
