package basicjavapckg;

public class Nestedif {

	public static void main(String[] args) {
		// Nested if statement
		int age= 19;
		int weight=55;
		if (age>=18)
		{
			if(weight>=50)
			{
				System.out.println("Eligible for blood donation");
			}
			else
			{
				System.out.println("Under weight - not eligible for blood donation");
			
			}
		}
		else
		{
			System.out.println("under age - noty eligible for blood donation");
		}
				

	}

}
