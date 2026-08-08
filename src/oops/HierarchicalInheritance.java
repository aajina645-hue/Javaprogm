package oops;

class Phone{
	public void call() {
		System.out.println("calling");
	}
}
class Samsung extends Phone{
	public void samsungmthd() {
		System.out.println("samsung");
	}
}
class Iphone extends Phone{
	public void iphonemethd() {
		System.out.println("Iphone");
	}
}



public class HierarchicalInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Samsung ob=new Samsung();
       ob.samsungmthd();
       ob.call();
       
       Iphone i=new Iphone();
       i.call();
       i.iphonemethd();
	}

}
