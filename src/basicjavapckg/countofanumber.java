package basicjavapckg;

public class countofanumber {

	public static void main(String[] args) {
		// Count of a number
		int num=1234;
		int count=0;
		while(num>0)
		{
			count++;
			num = num / 10;
		}
		System.out.println("count of digits = "+count);
		
		

	}

}
