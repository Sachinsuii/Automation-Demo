package objectmethodpckg;

import java.util.Scanner;

public class Vowelcountmethod {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string :");
		String str =sc.next();
		Vowelcountmethod ob = new Vowelcountmethod();
		int vwlcnt=ob.Vowelcountmethod(str);
		System.out.println("Vowel count in entered string = "+vwlcnt);
		

	}
	public int Vowelcountmethod(String str)
	{
		int count=0;
		for(int i=0;i<str.length();i++)
		{
			char c=str.charAt(i);
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
			{
				count++;
			}
					
		}
		return count;
			
	}
		
	

}
