package Studybasics;

public class Differentmethods {

	public static void main(String[] args) {
		Differentmethods obj1 = new Differentmethods();
		obj1.add();
		obj1.sub(50, 20);
		System.out.println("Multiplication = "+obj1.mul());
		System.out.println("Division = "+obj1.div(200, 100));
		

	}
	
	//1.method without returnType and without parameters
	
	public void add() {
		int a =10,b=20;
		int sum = a+b;
		System.out.println("Add = "+sum);
		
	}
	
	//2.method without returnType and with parameters
	
	public void sub(int a,int b) {
		int c=a-b;
		System.out.println("subtract = "+c);
		
	}
	
	//3.method with returnType and without parameters
	
	public int mul() {
		int a =10,b=20;
		int c=a*b;
		return c;
	}
	
	// 4.method with returnType and with parameters
	
	public int div(int a ,int b) {
		int c=a/b;
		return c;
		
	}
	

}
