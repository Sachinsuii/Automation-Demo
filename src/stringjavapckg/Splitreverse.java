package stringjavapckg;

import java.util.Scanner;

public class Splitreverse {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string :");
		String str = sc.nextLine();
		String[] st = str.split(" ");
		
		for(int i=st.length-1;i>=0;i--)
		{
			System.out.print(st[i]+" ");
		}
		

	}

}
