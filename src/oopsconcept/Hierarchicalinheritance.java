package oopsconcept;

class Animal1{
	public void animalMethod() {
		System.out.println("Animal Properties");
	}
} 

class Lion extends Animal1{
	public void lionMethod() {
		System.out.println("Lion Properties");
	}
}

class Tiger extends Animal1{
	public void tigerMethod() {
		System.out.println("Tiger Properties");
	}
}

public class Hierarchicalinheritance {

	public static void main(String[] args) {
		Lion ob = new Lion();
		ob.lionMethod();
		ob.animalMethod();
		
		Tiger ob1 = new Tiger();
		ob1.tigerMethod();
		ob1.animalMethod();
		
	}

}
