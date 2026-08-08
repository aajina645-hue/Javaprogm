package oops;

interface TVremote{
	void powerOn();
	void powerOff();
	
	
}
interface SmarTVremote extends TVremote{
	void volumeUp();
	void volumedown();

}
class TV implements SmarTVremote{

	@Override
	public void powerOn() {
		System.out.println("Tv is on");
		
	}

	@Override
	public void powerOff() {
		System.out.println("Tv is off");
		
	}

	@Override
	public void volumeUp() {
		System.out.println("Volume is increase");
		
	}

	@Override
	public void volumedown() {
		System.out.println("Volume is decrease");
		
	}
	
}

public class Interfacebasicprgm {

	public static void main(String[] args) {
		TV ob=new TV();
		ob.powerOn();
		ob.powerOff();
		ob.volumeUp();
		ob.volumedown();

	}

}
