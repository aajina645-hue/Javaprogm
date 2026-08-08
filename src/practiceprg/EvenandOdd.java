package practiceprg;
import java.util.Scanner;

public class EvenandOdd {

	public static void main(String[] args) {
		int num;
		int evensum=0;
		int oddsum=0;
		Scanner sc=new Scanner(System.in); 
		System.out.println("Enter numbers");
		for(int i=1;i<=10;i++) {
			
			 num = sc.nextInt(); 
			 if(num%2==0) {
					evensum=evensum+num;
				}
			 else{
				 oddsum=oddsum+num;
			 }
				
		           
		}
		System.out.println("Sum of even number"+evensum);
		System.out.println("Sum of odd number"+oddsum);

	}

}
