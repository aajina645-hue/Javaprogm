package oops;

public class MethodOverloading {

	public static void main(String[] args) {
		MethodOverloading ob=new MethodOverloading();
		ob.add(22,34,6);
		ob.add(23,4, 45);
		ob.add(23,45,12);
		ob.add(23,31);

	}
  public void add(int a,int b) {
	  int c=a+b;
	  System.out.println(c);
  }
  public void add(int a,int b,int c) {
	  int value=a+b+c;
	  System.out.println(value);
  }
  public void add(int a,double b) {
	  double c=a+b;
	  
  }
  public void add(double a,int b) {
	  double c=a+b;
	  System.out.println(c);
  }
}
