package programpkg;

public class NestedLoopdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age = 17, weight = 55;

		if (age >= 18) {
		    if (weight >= 50)
		    {
		        System.out.println("can donate blood");
		    } 
		    else 
		    {
		        System.out.println("cannot donate blood ");
		    }
		    
		} 
		else 
		{
		    System.out.println("Cant donate blood age is below 18");
		}
	}

}
