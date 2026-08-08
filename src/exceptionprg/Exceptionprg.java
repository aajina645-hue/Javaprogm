package exceptionprg;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Exceptionprg {

	public static void main(String[] args) throws FileNotFoundException{
		
			FileInputStream ob=new FileInputStream("E://File1.xlsx");
		
		
		try {
			int a=20,b=0,c;
			c=a/b;
			System.out.println(c);
		}
		catch(Exception e)
		{
			System.out.println("arithmatoc exception");
			System.out.println(e.getMessage());
			
		}
		System.out.println("end");
		
		try {
			String s=null;
			System.out.println(s.length());
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
        System.out.println("next code");
	}

}
