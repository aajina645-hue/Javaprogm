package Arrayprg;

import java.util.Scanner;

public class Vowelcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();

        Vowelcount obj = new Vowelcount(); 

        int result = obj.countVowels(str);  

        System.out.println("Number of vowels = " + result);
	    }
	public int countVowels(String str) {
		int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
            
        }
        return count;
       
		
	}
}



	
	
	    



