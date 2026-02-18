package oopsconcept;

class Parent1{
	public void job() {
		System.out.println("Engineer");
	}
	public void phone() {
		System.out.println("8590764588");
	}
	
}

class Son extends Parent1{

	@Override
	public void job() {
		System.out.println("Doctor");
		super.job();
	 
	}
	
	
}

public class Methodoverriding {

	public static void main(String[] args) {
		Son ob = new Son();
		ob.job();
		ob.phone();
		

	}

}
