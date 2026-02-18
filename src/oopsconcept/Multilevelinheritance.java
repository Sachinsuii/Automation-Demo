package oopsconcept;

class Animals {
	public void animalMethod() {
		System.out.println("Animal Properties");
	}
}

class Dog extends Animals{
	public void dogMethod() {
		System.out.println("Dog Properties");
		
	}
}

class Pup extends Dog{
	public void pupMethod() {
		System.out.println("Pup Properties");
	}
}





public class Multilevelinheritance {

	public static void main(String[] args) {
		Pup ob= new Pup();
		ob.pupMethod();
		ob.dogMethod();
		ob.animalMethod();

	}

}
