package basicjavapckg;

public class Nestedfor {

	public static void main(String[] args) {
		// NESTED FOR
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=3;j++)
			{
				System.out.print("* ");//* * *
			}
			System.out.println();
		
			
		
		
			
		
			
		}
		//printing day1 - day5 working times
		for(int i=1;i<=5;i++)
		{
			System.out.println("DAY"+i);
			for(int j=1;j<=9;j++)
			{
				System.out.println((j+8)+" - "+(j+9));
			}
		}

	}

}
