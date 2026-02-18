package basicjavapckg;

public class reversewhileloop {

	public static void main(String[] args) {
		// Reverse string n=6534 to 4356
		int n=6534;
		int rem=0;
		int rev=0;
		while(n>0)//6534>0
		{
			rem = n % 10;
			rev = rev * 10 + rem;
			n = n / 10;
		}
		System.out.println("Reversed number ="   +  rev);
		

	}

}
