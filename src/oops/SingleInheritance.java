package oops;

class Parent{
	int a=10;
	public void parentmthd() {
		System.out.println("parentmethod");
	}
}


class Child extends Parent{
	public void childmthd() {
		System.out.println("child method");
	}
}





public class SingleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child ob=new Child();
		System.out.println(ob.a);
		ob.parentmthd();
		ob.childmthd();

	}

}
