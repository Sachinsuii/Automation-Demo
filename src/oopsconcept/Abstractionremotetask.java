package oopsconcept;
interface TvRemote{
	public void keys();
	public void designs();
}
interface SmartTvRemote{
	public void net();
	
}
class Tv implements SmartTvRemote{
	public void keys() {
		System.out.println("Keys of the Tv Remote");
	}
	public void designs() {
		System.out.println("Design of the Tv Remote");
	}
	public void net() {
		System.out.println("Internet connection of the Smart TV");
	}
}
public class Abstractionremotetask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Tv ob1=new Tv();
		ob1.keys();
		ob1.designs();
		ob1.net();
	}

}

