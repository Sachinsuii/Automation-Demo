package basicjavapckg;

import java.util.Scanner;

public class Scannerarray {

	public static void main(String[] args) {
		//
		Scanner sc =  new Scanner(System.in);
		
		int[] a = new int[10];
		System.out.println("Enter numbers :");
		for(int i=0;i<10;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("entered numbers are :");
		for(int i=0;i<10;i++)
		{
			System.out.println(a[i]);
		}
			

	}

}
