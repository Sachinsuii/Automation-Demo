package stringjavapckg;

import java.util.Scanner;

public class Reversingstring {

	public static void main(String[] args) {
		// Reversing a string
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a string :");
		String sr = sc.next();
		String rev="";
		
		for(int i =sr.length()-1;i>=0;i--)
		{
			rev = rev+sr.charAt(i);
			
		}
		System.out.println("Reversed string = "+rev);
				
		

	}

}
