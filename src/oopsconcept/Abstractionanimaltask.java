package oopsconcept;

interface BasicAnimal{
	public void eat();
	public void sleep();
}

class Monkey{
	public void jump() {
		System.out.println("Monkey can jump");
	}
	public void bite() {
		System.out.println("Monkey can bite");
	}
}
class Human extends Monkey implements BasicAnimal{
	
	public void eat() {
		System.out.println("Human can eat");
		
	}
	public void sleep() {
		System.out.println("Human can sleep");
		
	}
	public void speak() {
		System.out.println("Human can speak");
	}
	
}

public class Abstractionanimaltask {

	public static void main(String[] args) {
		Human ob = new Human();
		ob.bite();
		ob.eat();
		ob.jump();
		ob.speak();
		ob.sleep();
		
	}

}
