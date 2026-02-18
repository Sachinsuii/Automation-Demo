package objectmethodpckg;

public class Cars {
	String carModel;
	String color;
	String brand;
	
	public static void main(String[] args) {
		Cars ob1 = new Cars();
		ob1.brand ="TOYOTA";
		ob1.carModel="LAND CRUISER";
		ob1.color="White";
		ob1.carsDetails();
		
		Cars ob2 = new Cars();
		ob2.brand ="LAND ROVER";
		ob2.carModel="DEFENDER";
		ob2.color="Black";
		ob2.carsDetails();
		
		Cars ob3 = new Cars();
		ob3.brand ="BENZ";
		ob3.carModel="MAYBACH";
		ob3.color="red";
		ob3.carsDetails();
		
		

	}//METHOD CREATION - Accessmodifier returntype/void methodName(){code;}
	public void carsDetails() {
		System.out.println(brand);
		System.out.println(carModel);
		System.out.println(color);
	}

}
