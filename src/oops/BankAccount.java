package oops;

public class BankAccount {
	int accountnumber;
	String holdername;
	double balance;
	
	public BankAccount(int accountnumber,String holdername,double balance)
	{
		this.accountnumber=accountnumber;
		this.holdername=holdername;
		this.balance=balance;
	}
	public void display() {
		System.out.println("Account"+accountnumber);
		System.out.println("Accountholdername"+ holdername);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      BankAccount b=new BankAccount(110,"ammu",10000);
      b.display();
      
	}

}
