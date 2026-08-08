package oops;


class Animal{
	public void animalmthd() {
		System.out.println("Animalmethd");
		
	}
}

class Dog extends Animal{
	public void doganimal() {
		System.out.println("doganimal");
	}
}

class Puppy extends Dog{
	public void puppymethd() {
		System.out.println("puppymethd");
	}
}
public class MultilevelInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Puppy p=new Puppy();
		p.animalmthd();
		p.doganimal();
		p.puppymethd();
		
	}

}
