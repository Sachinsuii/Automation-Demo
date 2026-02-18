package basicjavapckg;

import java.util.Scanner;

public class Arraysum {

	public static void main(String[] args) {
		
			Scanner sc = new Scanner(System.in);
			
			System.out.println("enter array size :");
			int size = sc.nextInt();
			int[] ar = new int[size];
			int sum=0;
			System.out.println("Enter numbers :");
			
			for(int i=0;i<size;i++)
			{
				ar[i]=sc.nextInt();
				sum=sum + ar[i];
			}
			
			System.out.println("Array elemets Sum = "+sum);
			System.out.println("Array elemets Average = "+sum/size);

			}

		

	}


