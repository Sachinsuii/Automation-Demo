package oopsconcept;

interface Bike{
	public void acceleration();
	public void speed();
}

class Pulsar implements Bike{

	@Override
	public void speed() {
		System.out.println("Pulsar speed");	
	}

	@Override
	public void acceleration() {
		System.out.println("Pulsar acceleration");	
	}
}
class Bullets implements Bike{
	@Override
	public void speed() {
		System.out.println("Bullet speed");	
	}
	@Override
	public void acceleration() {
		System.out.println("Bullet acceleration");
	}
	
	
}


public class Abstractioninterface {

	public static void main(String[] args) {
		Bullets ob = new Bullets();
		ob.acceleration();
		ob.speed();	
}

}
