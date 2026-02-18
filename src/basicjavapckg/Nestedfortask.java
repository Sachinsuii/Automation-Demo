package basicjavapckg;

public class Nestedfortask {

	public static void main(String[] args) {
		// NESTED FOR TASK
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print("* ");
				
			}
			System.out.println();
		}
		
		//print 1,2,3,4,5,6
		int num=1;
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(num++);
			}
			System.out.println();
		}

	}

}
