package Decisionstatements;

public class SwitchCalculator {

	public static void main(String[] args) {
		// SWITCH CALCULATOR
		int a=30,b=20;
		
		char c = '/';
		
		switch(c)
		{
		case '+':System.out.println("ADDITION = "+(a+b));
		break;
		
		case '-':System.out.println("SUBTRACTION = "+(a-b));
		break;
		
		case '/':System.out.println("DIVISION = "+(a/b));
		break;
		
		case '*':System.out.println("MULTIPLICATION = "+(a*b));
		break;
		
		default : System.out.println("INVALID OPERATION");
		
		}
	}

}
