package Iterativestatements;

public class ReverseWhileLoop {

	public static void main(String[] args) {
		//Reversing n=6534 as n=4356
		
		int n = 6534;
		int rem=0;
		int rev=0;
		
		while(n>0)
		{
			rem=n % 10;
			rev=rev * 10 + rem;
			n=n/10;	
		}
		System.out.println("REVERSED NUMBER = "+rev);
	}

}
