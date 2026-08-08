package oops;
class Phone1{
	public void msg() {
		System.out.println("message");
	}
}
class Iphone1 extends Phone1{

	@Override
	public void msg() {
		System.out.println("iphone message");
		super.msg();
	}
	
}

public class MethodOveride {

	public static void main(String[] args) {
		Iphone1 ob=new Iphone1();
		ob.msg();

	}

}
