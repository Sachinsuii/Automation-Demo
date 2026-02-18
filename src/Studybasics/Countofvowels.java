package Studybasics;

import java.util.Scanner;

public class Countofvowels {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string = ");
		String str = sc.next();
		Countofvowels  ob = new Countofvowels();
		System.out.println("Vowelcount in entered string = "+ob.Countofvowels(str));
		

	}
	public int Countofvowels(String str) {
		int count=0;
		for(int i=0;i<str.length();i++)
		{
			char c =  str.charAt(i);
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
			{
				count++;
			}
		}
		return count;
	}

}
