package oops;

interface Bike
{
	void speedlimit();
	void colour();
	void bluetooth();
	
}
interface Bikeshop{
	void workshop();
	
}
class Honda implements Bike,Bikeshop{

	@Override
	public void workshop() {
		System.out.println("honda workshop");
		
	}

	@Override
	public void speedlimit() {
		System.out.println("Speedlimit of honda");
		
	}

	@Override
	public void colour() {
		System.out.println("honda black");
		
	}

	@Override
	public void bluetooth() {
		System.out.println("honda bluetooth connection");
		
	}
	
}
public class Interfaceprgm {

	public static void main(String[] args) {
		Bike ob=new Honda();
		ob.bluetooth();
		ob.speedlimit();
		ob.colour();
		
		
	          

	}

}
