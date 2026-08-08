package Arrayprg;

import java.util.Scanner;

public class AreaOfShapes {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in) ;
		
		AreaOfShapes ob=new AreaOfShapes();
		ob.triangle();
		System.out.println("enter a number");
		int r=sc.nextInt();
		ob.circle(r);
		int result=ob.rectangle(10,20);
		System.out.println("Area of rectangle"+result);
		
		ob.square(12);
		
	}
	//without parameter and without returntype
	public void triangle() {
		
		System.out.println("Enter breadth");
		Scanner sc=new Scanner(System.in) ;
		
		
		double b=sc.nextInt();
		System.out.println("Enter height");
		double h=sc.nextInt();
	
		double area=0.5*b*h;
		System.out.println("Area of triangle"+area);
	}
	// without returntype and with parameter
	public void circle(int r) {
		double circle=3.14*r*r;
		System.out.println("Area of circle"+circle);
		
	}
	//with returntype and with parameter
	public int rectangle(int l,int b) {
		int r=l*b;
		return r;
		
	}
	//with parameter and without returntype
	public void square(int a) {
		int square=a*a;
	     System.out.println("Area of square"+square);
	}
	
}
