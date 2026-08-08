package oops;

import java.util.Scanner;

interface Bank{
	void accountInfo();
	void balance();
	void withdraw();
	void deposit();
	
}
class User implements Bank{
	static String bankname="state bank";
	int accNo;
	String name;
	double bal;
	Scanner sc=new Scanner(System.in);
	

	@Override
	public void accountInfo() {
		System.out.println("Enter account number");
		accNo=sc.nextInt();
		
		System.out.println("enter account holder name");
		name=sc.next();
		
		System.out.println("enter first value");
		bal=sc.nextDouble();
		
	}

	@Override
	public void balance() {
		System.out.println("Bank name"+bankname);
		System.out.println("Account no "+accNo);
		System.out.println("NAme "+name);
		System.out.println("Balance" +bal);
		
	}

	@Override
	public void withdraw() {
		System.out.println("enter a value to withdraw");
		int withDraw = sc.nextInt();
		
		
	}

	@Override
	public void deposit() {
		System.out.println("enter deposited value");
		int ammount = sc.nextInt();
		bal=bal+ammount;
		System.out.println("Total balance"+ bal);
	    
		
	}
	
}

public class BankInterfaceprg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("welcome");
		System.out.println("enter you choice\naccountinfo 2.balance 3.withdraw 4.deposit");
		int choice=sc.nextInt();
		
		
		User ob=new User();
		switch(choice)
		{
		case 1:ob.accountInfo();
		break;
		case 2:ob.balance();
		break;
		case 3:ob.withdraw();
		break;
		case 4:ob.deposit();
		break;
		default:System.out.println("invalid choice");
		}
		
		


	}

}
