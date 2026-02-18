package objectmethodpckg;

public class Methods {

	public static void main(String[] args) {
		
         Methods obj1 = new Methods();
         obj1.add();
         obj1.subtract(50, 30);
         System.out.println("multiplication = "+obj1.mul());
         System.out.println("Division = "+ obj1.div(100, 50));
         
	}//1.method without returnType and without parameters
	public void add() {
		int a =10;
		int b =20;
		int sum = a+b;
		System.out.println("Addition = "+ sum);
	}
	
	
//	2.Method without returnType and with parameters
	public void subtract(int a,int b) {
		int c=a-b;
		System.out.println("Subtraction = "+c);
		
	}
	
	
//  3.Method with returnType and without parameters
	public int mul() {
		int a=10,b=20,c;
		c=a*b;
		return c;
		
	}
	
//  4.Method with returnType and with parameters
	public int div(int a , int b) {
		int c=a/b;
		return c;
	}

}
