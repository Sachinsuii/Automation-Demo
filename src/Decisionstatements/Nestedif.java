package Decisionstatements;

public class Nestedif {

	public static void main(String[] args) {
		int age=31;
		int weight=40;
		if (age>=18)
		{
			if(weight>=50)
			{
				System.out.println("eligible for donation");
			}
			else
			{
				System.out.println("under weight not eligible for blood donation");
			}
		}
		else
		{
			System.out.println("under age not eligible for blood donation");
		}
	}

}
