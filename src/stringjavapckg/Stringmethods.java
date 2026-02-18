package stringjavapckg;

import java.util.Scanner;

public class Stringmethods {

	public static void main(String[] args) {
		// String methods
		String s = "HAPPY";
		String s1 = "HAPPY NEW YEAR ";
		String s2 = "happy";
		//concat()
		System.out.println(s.concat(s1));
		System.out.println(3+5+s+8+2+s1);//after 5 there is a string s so 8 and 2 will combine
		
		//contains()
		System.out.println(s1.contains(s));
		
		//equals & equalIgnoreCase
		System.out.println(s.equals(s2));//java is case sensitive so s is not equal to s1
		System.out.println(s.equalsIgnoreCase(s2));
		
		//startsWith & endsWith
		System.out.println(s1.startsWith("HAPPY"));
		System.out.println(s1.endsWith("year"));
		
		//trim()
		String s3 = "          welcome";
		System.out.println(s3);
		System.out.println(s3.trim());
		
		//length()
		String s4 = "Good morning";
		System.out.println(s4.length());
		
		//charAt()
		System.out.println(s4.charAt(5));
		
		//substring()
		System.out.println(s4.substring(0,5));
		
		//split
		String s5 = "Hello Welcome to Luminar";
		String[] ar=s5.split(" ");
		for(String v:ar)
		{
			System.out.println(v);
		}
		
		//toCharArray
		char[] arr=s5.toCharArray();
		for(char v1:arr)
		{
			System.out.println(v1);
		}
		
		//replace()
		System.out.println(s5.replace("Hello","Hi"));
		
		//toUppercase & toLowercase
		System.out.println(s5.toUpperCase());
		System.out.println(s5.toLowerCase());
		
		
		

	}

}
