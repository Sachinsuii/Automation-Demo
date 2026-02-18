package Studybasics;

public class Areamethod {

	public static void main(String[] args) {
		Areamethod obj = new Areamethod();
		obj.triangle();
		obj.square(5);
		System.out.println("area of rectangle="+obj.rectangle());
		System.out.println("area of circle = "+obj.circle(7));

	}
	
	public void triangle() {
		int b=10,h=20;
		double area = 0.5*b*h;
		System.out.println("area of triangle="+area);
	}
	
	public void square(int a) {
		int area=a*a;
		System.out.println("area of square="+area);
		
	}
	
	public int rectangle() {
		int l=20,b=80;
		int area=l*b;
		return area;
	}
	
	public double circle(int r) {
		double area=3.14*r*r;
		return area;
		
		
	}

}
