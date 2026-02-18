package Iterativestatements;

public class CountOfNumbere {

	public static void main(String[] args) {
		//Count Of Number
		
		int num=153;
		int count=0;
		
		while(num>0)
		{
			num=num/10;
			count++;
		}
		System.out.println(count);

	}

}
