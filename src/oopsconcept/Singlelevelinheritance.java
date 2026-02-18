package oopsconcept;

class parent{
	int age;
	
	public void parentMethod() {
		System.out.println("Parent properties");
	}
}
class Child extends parent{
	public void childMethod() {
		System.out.println("Child properties");
	}
}

public class Singlelevelinheritance {

	public static void main(String[] args) {
		Child ob = new Child();
		ob.childMethod();
		ob.parentMethod();

	}

}
