package Iterativestatements;

public class NestedForTask {

	public static void main(String[] args) {
		// printing star using nested for like 3rows and 3 columns
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
		
		//print 123456 as pyramid
		int num = 1;
		
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(num + " ");
				num++;
			}
			System.out.println();
		}

	}

}
