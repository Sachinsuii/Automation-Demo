package Iterativestatements;

public class ArmstrongWhileLoop {

	public static void main(String[] args) {
		// ARMSTRONG NUMBER
		int n=153;
		int temp=n;
		int rem=0;
		int sum=0;
		
		while(n>0) //153   15    1    0
		{
			rem=n%10;  //153%10=3   15%10=5   1%10=1
			sum=sum+rem*rem*rem;  //0+27=27  27+125=152  152+1=153
			n=n/10;  //153/10=15   15/10=1   1/10=0
		}
		if(temp==sum)
		{
			System.out.println("Entered Number is an armstrong number");
		}
		else
		{
			System.out.println("Not an armstrong number");
		}
					
					
					
		}
		

	}


