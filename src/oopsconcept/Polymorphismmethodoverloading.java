package oopsconcept;

public class Polymorphismmethodoverloading {
	
	public void add() {
		int a=10,b=20,c;
		c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	
	public void add(double a,int b)
	{
		double c=a+b;
		System.out.println(c);
	}
	
	

	public static void main(String[] args) {
		Polymorphismmethodoverloading ob = new Polymorphismmethodoverloading();
		ob.add();
		ob.add(10, 20);
		ob.add(2.5, 10);
		

	}

}
