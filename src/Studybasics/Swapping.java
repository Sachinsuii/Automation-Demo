package Studybasics;

public class Swapping {

	public static void main(String[] args) {
		// swapping without a 3rd variable
		
		int a1 = 20;
		int b1 = 30;
		a1=a1+b1;
		b1=a1-b1;
		a1=a1-b1;
		System.out.println("a1 = "+a1);
		System.out.println("b1 = "+b1);
		
		//swapping using a 3rd variable
	int a=50;
	int b=40;
	int c;
	
	c=a;
	a=b;
	b=c;
	System.out.println("a = "+a);
	System.out.println("b = "+b);
}
}