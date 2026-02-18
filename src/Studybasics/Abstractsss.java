package Studybasics;

abstract class Cars{
	abstract public void mileage();
	public void speedLimit() {
		System.out.println("CAR Speed Limit");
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

public class Abstractsss {

	public static void main(String[] args) {
		Kia ob = new  Kia();
		ob.speedLimit();
		ob.mileage();
		
		Lexus ob1  = new Lexus();
		ob1.speedLimit();
		ob1.mileage();
		

	}

}
