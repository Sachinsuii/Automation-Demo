package oopsconcept;

public class Staticpg {
	int stId;
	String stName;
	static String companyName="Luminar";
	static final double pi=3.14;
	

	public static void main(String[] args) {
		Staticpg ob = new Staticpg();
		System.out.println(companyName);
		System.out.println(pi);
		ob.stId =  102;
		ob.Details();
		

	}
	public void Details() {
		System.out.println(stId);
	}

}
