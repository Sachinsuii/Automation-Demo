package basicjavapckg;

import java.util.Scanner;

public class Switchcalculator {

	public static void main(String[] args) {
		// CALCULATOR
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number = ");
		int a=sc.nextInt();
		System.out.println("Enter 2nd number = ");
		int b=sc.nextInt();
		
		char c = sc.next().charAt(0);
		
		
		switch(c)
		{
		case '+': System.out.println(a+b);
		break;
		
		case '-': System.out.println(a-b);
		break;
		
		case '*': System.out.println(a*b);
		break;
		
		case '/': System.out.println(a/b);
		break;
		
		default:System.out.println("invalid expression");
		}

	}

}
