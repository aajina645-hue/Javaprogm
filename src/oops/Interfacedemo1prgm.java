package oops;
interface BasicAnimal {
	void eat();
	void sleep();
	
}
class Monkey{
	public void jump() {
		System.out.println("monkey is jumping");
	}
	public void bite() {
		System.out.println("monkey is bitting");
	}
}
class Human extends Monkey implements BasicAnimal{

	@Override
	public void eat() {
		System.out.println("human is eating");// TODO Auto-generated method stub
		
	}

	@Override
	public void sleep() {
		System.out.println("human is sleeping");
		
	}
	public void speak() {
		System.out.println("human is speaking");
	}
	
}
public class Interfacedemo1prgm {

	public static void main(String[] args) {
		Human h=new Human();
		h.jump();
		h.bite();
		h.speak();
		h.eat();
		h.sleep();

	}

}
