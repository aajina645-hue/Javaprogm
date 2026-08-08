package Arrayprg;

public class Methodprg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Methodprg ob=new Methodprg();
		ob.add();
		ob.sub(30, 2);
		int result=ob.mul(30, 2);
		System.out.println("multiplication"+result);
		double res=ob.div();
		System.out.println("Division"+res);
		
		

	}
	
	//without returntype without parameter
	public void add() {
		int a=20,b=50,c;
		c=a+b;
		System.out.println("Sum="+c);
	}
	
	//without returntype and with parameter
	public void sub(int a,int b)
	{
		int c=a-b;
		System.out.println("subtraction"+c);
	}
    //with returntype and with parameter
	public int mul(int a,int b) {
		int c=a*b;
		return c;
		
	}
	// with returntype and without parameter
	public double div() {
		double a=30,b=2,c;
		c=a/b;
		return c;
		
	}
}
