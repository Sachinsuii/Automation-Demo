package oopsconcept;

class Vehicle{
	public void drive() {
		System.out.println("DRIVING");
	}
}

class Car extends Vehicle{

	@Override
	public void drive() {
		super.drive();
		System.out.println("Repairing a car");
	}
	
	}


public class Polymorphismtask {
	
	public static void main(String[] args) {
		Car ob = new Car();
		ob.drive();
		

	}

}
