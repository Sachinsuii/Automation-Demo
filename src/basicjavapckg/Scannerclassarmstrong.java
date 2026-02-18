package basicjavapckg;

import java.util.Scanner;

public class Scannerclassarmstrong {

	public static void main(String[] args) {
		// ARMSTRONG number using Scanner class
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		 int temp = n;
	     int rem = 0;
	     int sum = 0;
				
		while(n>0)
		{
		    rem = n % 10;
		    sum = sum + (rem*rem*rem);
		    n = n/10;
		}
		if(temp==sum)
		{
			System.out.println("Entered number is a armstrong number");
		}
		else
		{
			System.out.println("not an armstrong number");
		}
			

	}


	}


