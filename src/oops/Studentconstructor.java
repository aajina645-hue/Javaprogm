package oops;

public class Studentconstructor {
	int stid;
	String stname;
	
	public Studentconstructor(int stid,String stname) {
		this.stid=stid;
		this.stname=stname;
	}
	public void display() {
		System.out.println("stid" +stid);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Studentconstructor s1=new Studentconstructor(101,"alana");
		s1.display();

	}

}
