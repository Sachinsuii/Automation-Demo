package oopsconcept;

abstract class Cars{
	abstract public void mileage();
	public void speedLimit() {
		System.out.println("Car Speed Limit");
	}
}

class Kia extends Cars{

	@Override
	public void mileage() {
		System.out.println("KIA - Mileage");
		
	}
}	

class Lexus extends Cars{

	@Override
	public void mileage() {
		System.out.println("LEXUS - Mileage");
		
	}
	
}
public class Abstractionabstractclass {

	public static void main(String[] args) {
	Kia ob = new Kia();
	
	ob.mileage();
	ob.speedLimit();

	}

}
